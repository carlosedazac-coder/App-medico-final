package dto;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Sistema Gestor de Citas DEPURADO (sin Historiales ni Recetas)
 * Solo gestiona: Médicos, Pacientes, Citas y Especialidades
 */
public class SistemaGestorCitas implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Medico> medicos;
    private List<Paciente> pacientes;
    private List<Cita> citas;
    private Especialidad[] especialidades;

    private int contadorCitas;

    // Nombres de archivos
    private static final String ARCHIVO_TEXTO = "sistema_datos.txt";
    private static final String ARCHIVO_BINARIO = "sistema_datos.dat";

    public SistemaGestorCitas() {
        medicos = new ArrayList<>();
        pacientes = new ArrayList<>();
        citas = new ArrayList<>();
        contadorCitas = 1;

        cargarEspecialidadesPredeterminadas();

        // Intentar cargar desde archivo, si no existe cargar datos de prueba
        if (!cargarDesdeArchivo()) {
            cargarMedicosPrueba();
            cargarPacientesPrueba();
            cargarCitasPrueba();
        }
    }

    // ========== MÉTODOS DE PERSISTENCIA ==========

    public boolean guardarEnArchivo() {
        boolean txtOk = guardarEnTexto();
        boolean datOk = guardarEnBinario();
        return txtOk && datOk;
    }

    private boolean guardarEnTexto() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_TEXTO))) {
            pw.println("=".repeat(60));
            pw.println("SISTEMA DE GESTIÓN MÉDICA - DATOS");
            pw.println("=".repeat(60));
            pw.println();

            // Médicos
            pw.println(">>> MÉDICOS REGISTRADOS (" + medicos.size() + ")");
            pw.println("-".repeat(60));
            for (Medico m : medicos) {
                pw.println("ID: " + m.obtenerId());
                pw.println("Nombre: " + m.obtenerNombreCompleto());
                pw.println("Email: " + m.obtenerEmail());
                pw.println("Teléfono: " + m.obtenerTelefono());
                pw.println("Especialidad: " + m.obtenerEspecialidad());
                pw.println("Registro Médico: " + m.obtenerNumeroRegistroMedico());
                pw.println("Estado: " + m.obtenerEstado());
                pw.println();
            }

            // Pacientes
            pw.println(">>> PACIENTES REGISTRADOS (" + pacientes.size() + ")");
            pw.println("-".repeat(60));
            for (Paciente p : pacientes) {
                pw.println("ID: " + p.obtenerId());
                pw.println("Nombre: " + p.obtenerNombreCompleto());
                pw.println("Edad: " + p.obtenerEdad() + " años");
                pw.println("Email: " + p.obtenerEmail());
                pw.println("Teléfono: " + p.obtenerTelefono());
                pw.println("Tipo Sangre: " + p.obtenerTipoSangre());
                pw.println("Contacto Emergencia: " + p.obtenerContactoEmergencia());
                pw.println("Estado: " + p.obtenerEstado());
                pw.println("Inasistencias: " + p.obtenerInasistencias());

                if (!p.obtenerHistorial().isEmpty()) {
                    pw.println("Historial de notas:");
                    for (String nota : p.obtenerHistorial()) {
                        pw.println("  - " + nota);
                    }
                }
                pw.println();
            }

            // Citas
            pw.println(">>> CITAS PROGRAMADAS (" + citas.size() + ")");
            pw.println("-".repeat(60));
            for (Cita c : citas) {
                pw.println(c.obtenerInformacionCompleta());
                pw.println();
            }

            pw.println("=".repeat(60));
            pw.println("FIN DEL ARCHIVO");
            pw.println("=".repeat(60));

            return true;
        } catch (IOException e) {
            System.err.println("Error al guardar en archivo de texto: " + e.getMessage());
            return false;
        }
    }

    private boolean guardarEnBinario() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_BINARIO))) {
            oos.writeObject(medicos);
            oos.writeObject(pacientes);
            oos.writeObject(citas);
            oos.writeInt(contadorCitas);
            return true;
        } catch (IOException e) {
            System.err.println("Error al guardar en archivo binario: " + e.getMessage());
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    private boolean cargarDesdeArchivo() {
        File archivoDat = new File(ARCHIVO_BINARIO);
        if (!archivoDat.exists()) {
            return false;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_BINARIO))) {
            medicos = (List<Medico>) ois.readObject();
            pacientes = (List<Paciente>) ois.readObject();
            citas = (List<Cita>) ois.readObject();
            contadorCitas = ois.readInt();
            return true;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar desde archivo: " + e.getMessage());
            return false;
        }
    }

    // ========== MÉTODOS: MÉDICOS ==========

    public Medico autenticarMedico(String cedula, String clave) {
        if (cedula == null || clave == null) return null;
        for (Medico m : medicos) {
            if (m != null && cedula.equals(m.obtenerId()) && clave.equals(m.obtenerClave())) {
                return m;
            }
        }
        return null;
    }

    public boolean registrarMedico(Medico nuevoMedico) {
        if (nuevoMedico == null || nuevoMedico.obtenerId() == null) return false;
        if (buscarMedicoPorId(nuevoMedico.obtenerId()) != null) return false;
        medicos.add(nuevoMedico);
        return true;
    }

    public Medico buscarMedicoPorId(String idMedico) {
        if (idMedico == null) return null;
        for (Medico m : medicos) {
            if (m != null && idMedico.equals(m.obtenerId())) return m;
        }
        return null;
    }

    public Medico[] obtenerMedicosArray() {
        return medicos.toArray(new Medico[0]);
    }

    // ========== MÉTODOS: PACIENTES ==========

    public boolean registrarPaciente(Paciente p) {
        if (p == null || p.obtenerId() == null) return false;
        if (buscarPacientePorId(p.obtenerId()) != null) return false;
        pacientes.add(p);
        return true;
    }

    public Paciente buscarPacientePorId(String idPaciente) {
        if (idPaciente == null) return null;
        for (Paciente p : pacientes) {
            if (p != null && idPaciente.equals(p.obtenerId())) return p;
        }
        return null;
    }

    public Paciente[] obtenerPacientesArray() {
        return pacientes.toArray(new Paciente[0]);
    }

    // ========== MÉTODOS: INASISTENCIAS (NUEVOS) ==========

    /**
     * Registra una inasistencia para un paciente
     * Incrementa contador y bloquea si llega a 3
     */
    public boolean registrarInasistenciaPaciente(String idPaciente) {
        Paciente p = buscarPacientePorId(idPaciente);
        if (p == null) return false;

        p.registrarInasistencia();

        // Agregar nota al historial
        String nota = "Inasistencia registrada. Total: " + p.obtenerInasistencias();
        if ("Bloqueado".equals(p.obtenerEstado())) {
            nota += " - PACIENTE BLOQUEADO POR 3 INASISTENCIAS";
        }
        p.obtenerHistorial().add(nota);

        return true;
    }

    /**
     * Desbloquea un paciente y resetea sus inasistencias
     */
    public boolean desbloquearPaciente(String idPaciente) {
        Paciente p = buscarPacientePorId(idPaciente);
        if (p == null) return false;

        p.establecerEstado("Activo");
        p.establecerInasistencias(0);
        p.obtenerHistorial().add("Paciente desbloqueado - Inasistencias reseteadas a 0");

        return true;
    }

    // ========== MÉTODOS: ESPECIALIDADES ==========

    private void cargarEspecialidadesPredeterminadas() {
        this.especialidades = Especialidad.crearEspecialidadesPredeterminadas();
    }

    public String[] obtenerNombresEspecialidades() {
        if (especialidades == null) return new String[0];
        String[] res = new String[especialidades.length];
        for (int i = 0; i < especialidades.length; i++)
            res[i] = especialidades[i].obtenerNombre();
        return res;
    }

    // ========== MÉTODOS: CITAS ==========

    public Cita programarCita(String idPaciente, String idMedico, String fecha, String hora, String especialidad) {
        if (idPaciente == null || idMedico == null || fecha == null || hora == null) return null;

        Paciente p = buscarPacientePorId(idPaciente);
        Medico m = buscarMedicoPorId(idMedico);
        if (p == null || m == null) return null;

        // Verificar que el paciente no esté bloqueado
        if ("Bloqueado".equals(p.obtenerEstado())) {
            return null;
        }

        Cita c = new Cita();
        c.establecerIdCita("C" + (contadorCitas++));
        c.establecerIdPaciente(idPaciente);
        c.establecerIdMedico(idMedico);
        c.establecerFechaCita(fecha);
        c.establecerHoraCita(hora);
        c.establecerEspecialidad(especialidad);
        c.establecerEstado("Programada");
        citas.add(c);
        return c;
    }

    public Cita[] obtenerCitasPorMedicoYFecha(String idMedico, String fecha) {
        List<Cita> res = new ArrayList<>();
        if (idMedico == null || fecha == null) return new Cita[0];

        for (Cita c : citas) {
            if (c != null && idMedico.equals(c.obtenerIdMedico()) && fecha.equals(c.obtenerFechaCita())) {
                res.add(c);
            }
        }

        // Ordenar por hora
        Cita[] arrayRes = res.toArray(new Cita[0]);
        Arrays.sort(arrayRes);
        return arrayRes;
    }

    public Cita buscarCitaPorId(String idCita) {
        if (idCita == null) return null;
        for (Cita c : citas) {
            if (c != null && idCita.equals(c.obtenerIdCita())) return c;
        }
        return null;
    }

    // ========== INFO DE SISTEMA (UI) ==========

    public String obtenerInformacionSistema() {
        return "=== SISTEMA GESTOR CITAS ===" +
                "\nMédicos registrados: " + medicos.size() +
                "\nPacientes en sistema: " + pacientes.size() +
                "\nCitas programadas: " + citas.size() +
                "\nEspecialidades disponibles: " + (especialidades == null ? 0 : especialidades.length);
    }

    public String obtenerResumenMedicosCredenciales() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Medico m : medicos) {
            if (m == null) continue;
            sb.append("Médico ").append(i++)
                    .append(": ID=").append(m.obtenerId())
                    .append(", Clave=").append(m.obtenerClave() == null ? "(no establecida)" : m.obtenerClave())
                    .append("\n");
        }
        return sb.toString().trim();
    }

    // ========== CARGA DE DATOS DE PRUEBA ==========

    private void cargarMedicosPrueba() {
        Medico med1 = new Medico();
        med1.establecerId("12345678");
        med1.establecerNombre("Carlos");
        med1.establecerApellido("Mendoza");
        med1.establecerClave("medico123");
        med1.establecerTelefono("3001234567");
        med1.establecerEmail("carlos.mendoza@hospital.com");
        med1.establecerEspecialidad("Cardiología");
        med1.establecerNumeroRegistroMedico("RM-001");
        med1.establecerEstado("Activo");
        medicos.add(med1);

        Medico med2 = new Medico();
        med2.establecerId("87654321");
        med2.establecerNombre("María");
        med2.establecerApellido("González");
        med2.establecerClave("doc456");
        med2.establecerTelefono("3009876543");
        med2.establecerEmail("maria.gonzalez@hospital.com");
        med2.establecerEspecialidad("Pediatría");
        med2.establecerNumeroRegistroMedico("RM-002");
        med2.establecerEstado("Activo");
        medicos.add(med2);
    }

    private void cargarPacientesPrueba() {
        Paciente p1 = new Paciente();
        p1.establecerId("11111111");
        p1.establecerNombre("Juan");
        p1.establecerApellido("Pérez");
        p1.establecerEdad(45);
        p1.establecerEmail("juan.perez@email.com");
        p1.establecerTelefono("3001111111");
        p1.establecerTipoSangre("O+");
        p1.establecerContactoEmergencia("3007777777");
        p1.establecerInasistencias(0);
        p1.establecerEstado("Activo");
        pacientes.add(p1);

        Paciente p2 = new Paciente();
        p2.establecerId("22222222");
        p2.establecerNombre("Ana");
        p2.establecerApellido("López");
        p2.establecerEdad(8);
        p2.establecerEmail("ana.lopez@email.com");
        p2.establecerTelefono("3002222222");
        p2.establecerTipoSangre("A+");
        p2.establecerContactoEmergencia("3008888888");
        p2.establecerInasistencias(2);
        p2.establecerEstado("Activo");
        pacientes.add(p2);
    }

    private void cargarCitasPrueba() {
        Cita c1 = new Cita();
        c1.establecerIdCita("C" + (contadorCitas++));
        c1.establecerFechaCita("25/10/2024");
        c1.establecerHoraCita("07:00");
        c1.establecerIdPaciente("11111111");
        c1.establecerIdMedico("12345678");
        c1.establecerEspecialidad("Cardiología");
        c1.establecerEstado("Programada");
        citas.add(c1);

        Cita c2 = new Cita();
        c2.establecerIdCita("C" + (contadorCitas++));
        c2.establecerFechaCita("25/10/2024");
        c2.establecerHoraCita("09:00");
        c2.establecerIdPaciente("22222222");
        c2.establecerIdMedico("87654321");
        c2.establecerEspecialidad("Pediatría");
        c2.establecerEstado("Programada");
        citas.add(c2);
    }
}