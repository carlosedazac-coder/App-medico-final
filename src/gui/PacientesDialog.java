package gui;

import dto.Paciente;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Diálogo para gestionar pacientes CON CONTROL DE INASISTENCIAS
 */
public class PacientesDialog extends JDialog {
    private JList<String> listaPacientes;
    private DefaultListModel<String> modeloLista;
    private List<Paciente> pacientes;
    private SistemaGestorCitas sistema;

    public PacientesDialog(Frame owner, SistemaGestorCitas sistema, List<Paciente> pacientes) {
        super(owner, "Gestión de Pacientes", true);
        this.sistema = sistema;
        this.pacientes = pacientes;
        initComponents();
    }

    private void initComponents() {
        setSize(620, 420);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(8, 8));

        // Título
        JLabel titulo = new JLabel("Gestión de Pacientes", SwingConstants.CENTER);
        titulo.setFont(new Font("Tahoma", Font.BOLD, 14));
        add(titulo, BorderLayout.NORTH);

        // Lista de pacientes
        modeloLista = new DefaultListModel<>();
        cargarPacientesEnLista();

        listaPacientes = new JList<>(modeloLista);
        listaPacientes.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        add(new JScrollPane(listaPacientes), BorderLayout.CENTER);

        // Panel de botones
        JPanel p = new JPanel(new GridLayout(2, 3, 5, 5));

        JButton btnVerDetalles = new JButton("Ver Detalles");
        JButton btnVerHistorial = new JButton("Ver Historial");
        JButton btnAgregarNota = new JButton("Agregar Nota");
        JButton btnMarcarInasistencia = new JButton("Marcar Inasistencia");
        JButton btnDesbloquear = new JButton("Desbloquear");
        JButton btnCerrar = new JButton("Cerrar");

        p.add(btnVerDetalles);
        p.add(btnVerHistorial);
        p.add(btnAgregarNota);
        p.add(btnMarcarInasistencia);
        p.add(btnDesbloquear);
        p.add(btnCerrar);

        add(p, BorderLayout.SOUTH);

        // Listeners
        btnVerDetalles.addActionListener(e -> mostrarDetalles());
        btnVerHistorial.addActionListener(e -> mostrarHistorial());
        btnAgregarNota.addActionListener(e -> agregarNota());
        btnMarcarInasistencia.addActionListener(e -> marcarInasistencia());
        btnDesbloquear.addActionListener(e -> desbloquearPaciente());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void cargarPacientesEnLista() {
        modeloLista.clear();
        for (Paciente p : pacientes) {
            String estado = "Bloqueado".equals(p.obtenerEstado()) ? " [BLOQUEADO]" : "";
            String inasist = p.obtenerInasistencias() > 0 ? " (Inasist: " + p.obtenerInasistencias() + ")" : "";
            modeloLista.addElement(p.obtenerId() + " - " + p.obtenerNombreCompleto() + inasist + estado);
        }
    }

    private Paciente obtenerPacienteSeleccionado() {
        int idx = listaPacientes.getSelectedIndex();
        if (idx >= 0) return pacientes.get(idx);
        JOptionPane.showMessageDialog(this, "Seleccione un paciente primero.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
        return null;
    }

    private void mostrarDetalles() {
        Paciente p = obtenerPacienteSeleccionado();
        if (p == null) return;

        String estadoColor = "Bloqueado".equals(p.obtenerEstado()) ? "⚠ BLOQUEADO" : "✓ Activo";

        String msg = "═════════════════════════════════════\n" +
                "  DETALLES DEL PACIENTE\n" +
                "═════════════════════════════════════\n\n" +
                "ID: " + p.obtenerId() + "\n" +
                "Nombre: " + p.obtenerNombreCompleto() + "\n" +
                "Edad: " + p.obtenerEdad() + " años\n" +
                "Email: " + (p.obtenerEmail() != null ? p.obtenerEmail() : "No registrado") + "\n" +
                "Teléfono: " + p.obtenerTelefono() + "\n" +
                "Tipo sangre: " + p.obtenerTipoSangre() + "\n" +
                "Contacto emergencia: " + p.obtenerContactoEmergencia() + "\n\n" +
                "Estado: " + estadoColor + "\n" +
                "Inasistencias: " + p.obtenerInasistencias() + "/3\n\n" +
                "═════════════════════════════════════";

        JTextArea area = new JTextArea(msg);
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JOptionPane.showMessageDialog(this, area, "Detalles del Paciente",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarHistorial() {
        Paciente p = obtenerPacienteSeleccionado();
        if (p == null) return;

        if (p.obtenerHistorial().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay historial disponible.",
                    "Historial", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("═".repeat(50)).append("\n");
        sb.append("HISTORIAL DE: ").append(p.obtenerNombreCompleto()).append("\n");
        sb.append("═".repeat(50)).append("\n\n");

        int num = 1;
        for (String nota : p.obtenerHistorial()) {
            sb.append(num++).append(". ").append(nota).append("\n\n");
        }

        sb.append("═".repeat(50)).append("\n");
        sb.append("Total de registros: ").append(p.obtenerHistorial().size()).append("\n");
        sb.append("═".repeat(50));

        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JScrollPane sp = new JScrollPane(area);
        sp.setPreferredSize(new Dimension(500, 350));

        JOptionPane.showMessageDialog(this, sp, "Historial de " + p.obtenerNombre(),
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void agregarNota() {
        Paciente p = obtenerPacienteSeleccionado();
        if (p == null) return;

        String nota = JOptionPane.showInputDialog(this,
                "Ingrese nota para " + p.obtenerNombre() + ":",
                "Agregar Nota",
                JOptionPane.PLAIN_MESSAGE);

        if (nota != null && !nota.trim().isEmpty()) {
            p.obtenerHistorial().add("Nota médica: " + nota.trim());
            JOptionPane.showMessageDialog(this, "Nota agregada correctamente.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void marcarInasistencia() {
        Paciente p = obtenerPacienteSeleccionado();
        if (p == null) return;

        if ("Bloqueado".equals(p.obtenerEstado())) {
            JOptionPane.showMessageDialog(this,
                    "El paciente ya está bloqueado.\nUse 'Desbloquear' para reactivarlo.",
                    "Paciente Bloqueado",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Confirmar inasistencia de " + p.obtenerNombreCompleto() + "?\n" +
                        "Inasistencias actuales: " + p.obtenerInasistencias() + "/3\n\n" +
                        (p.obtenerInasistencias() == 2 ? "⚠ ADVERTENCIA: Al confirmar, el paciente será BLOQUEADO" : ""),
                "Confirmar Inasistencia",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean exito = sistema.registrarInasistenciaPaciente(p.obtenerId());

            if (exito) {
                if ("Bloqueado".equals(p.obtenerEstado())) {
                    JOptionPane.showMessageDialog(this,
                            "Inasistencia registrada.\n\n" +
                                    "⚠ PACIENTE BLOQUEADO POR 3 INASISTENCIAS ⚠\n\n" +
                                    "No podrá programar nuevas citas hasta ser desbloqueado.",
                            "Paciente Bloqueado",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Inasistencia registrada correctamente.\n" +
                                    "Total de inasistencias: " + p.obtenerInasistencias() + "/3",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                }
                cargarPacientesEnLista();
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar inasistencia.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void desbloquearPaciente() {
        Paciente p = obtenerPacienteSeleccionado();
        if (p == null) return;

        if (!"Bloqueado".equals(p.obtenerEstado())) {
            JOptionPane.showMessageDialog(this,
                    "El paciente no está bloqueado.",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Desbloquear a " + p.obtenerNombreCompleto() + "?\n\n" +
                        "Esto reseteará las inasistencias a 0 y\n" +
                        "permitirá programar nuevas citas.",
                "Confirmar Desbloqueo",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean exito = sistema.desbloquearPaciente(p.obtenerId());

            if (exito) {
                JOptionPane.showMessageDialog(this,
                        "Paciente desbloqueado correctamente.\n" +
                                "Inasistencias reseteadas a 0.",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
                cargarPacientesEnLista();
            } else {
                JOptionPane.showMessageDialog(this, "Error al desbloquear paciente.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}