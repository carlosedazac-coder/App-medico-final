package gui;

import dto.Cita;
import dto.Medico;
import dto.Paciente;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog para programar cita con ComboBox de horarios (bloques de 40 min)
 */
public class ProgramarCitaDialog extends JDialog {
    private JComboBox<String> cbPacientes;
    private JComboBox<String> cbMedicos;
    private JComboBox<String> cbEspecialidades;
    private JTextField tfFecha;
    private JComboBox<String> cbHora; // CAMBIADO A COMBOBOX
    private SistemaGestorCitas sistema;
    private Ventana parent;

    public ProgramarCitaDialog(Frame owner, SistemaGestorCitas sistema, Ventana parent) {
        super(owner, "Programar Cita", true);
        this.parent = parent;
        this.sistema = sistema;
        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        setSize(480, 300);
        setLocationRelativeTo(getParent());
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        cbPacientes = new JComboBox<>();
        cbMedicos = new JComboBox<>();
        cbEspecialidades = new JComboBox<>();
        tfFecha = new JTextField("25/10/2024");
        cbHora = new JComboBox<>(generarHorarios()); // NUEVO

        c.gridx = 0; c.gridy = 0; add(new JLabel("Paciente:"), c);
        c.gridx = 1; add(cbPacientes, c);

        c.gridx = 0; c.gridy = 1; add(new JLabel("Médico:"), c);
        c.gridx = 1; add(cbMedicos, c);

        c.gridx = 0; c.gridy = 2; add(new JLabel("Especialidad:"), c);
        c.gridx = 1; add(cbEspecialidades, c);

        c.gridx = 0; c.gridy = 3; add(new JLabel("Fecha (dd/mm/yyyy):"), c);
        c.gridx = 1; add(tfFecha, c);

        c.gridx = 0; c.gridy = 4; add(new JLabel("Hora:"), c);
        c.gridx = 1; add(cbHora, c);

        JPanel p = new JPanel();
        JButton btnProgramar = new JButton("Programar");
        JButton btnCancelar = new JButton("Cancelar");
        p.add(btnProgramar);
        p.add(btnCancelar);

        c.gridx = 0; c.gridy = 5; c.gridwidth = 2; add(p, c);

        btnProgramar.addActionListener(e -> programarCitaAction());
        btnCancelar.addActionListener(e -> dispose());
    }

    /**
     * Genera horarios en bloques de 40 minutos desde 07:00 hasta 20:00
     */
    private String[] generarHorarios() {
        String[] horarios = new String[20];
        int hora = 7;
        int minuto = 0;

        for (int i = 0; i < 20; i++) {
            horarios[i] = String.format("%02d:%02d", hora, minuto);

            minuto += 40;
            if (minuto >= 60) {
                minuto -= 60;
                hora++;
            }
        }

        return horarios;
    }

    private void cargarDatos() {
        cbPacientes.removeAllItems();
        for (Paciente p : sistema.obtenerPacientesArray()) {
            String estado = "Bloqueado".equals(p.obtenerEstado()) ? " [BLOQUEADO]" : "";
            cbPacientes.addItem(p.obtenerId() + " - " + p.obtenerNombreCompleto() + estado);
        }

        cbMedicos.removeAllItems();
        for (Medico m : sistema.obtenerMedicosArray()) {
            cbMedicos.addItem(m.obtenerId() + " - " + m.obtenerNombreCompleto());
        }

        cbEspecialidades.removeAllItems();
        for (String esp : sistema.obtenerNombresEspecialidades())
            cbEspecialidades.addItem(esp);
    }

    private void programarCitaAction() {
        if (cbPacientes.getSelectedItem() == null || cbMedicos.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione paciente y médico",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String pacienteItem = (String) cbPacientes.getSelectedItem();
        String medicoItem = (String) cbMedicos.getSelectedItem();
        String idPaciente = pacienteItem.split(" - ")[0].trim();
        String idMedico = medicoItem.split(" - ")[0].trim();
        String fecha = tfFecha.getText().trim();
        String hora = (String) cbHora.getSelectedItem();
        String esp = (String) cbEspecialidades.getSelectedItem();

        // Verificar si el paciente está bloqueado
        Paciente p = sistema.buscarPacientePorId(idPaciente);
        if (p != null && "Bloqueado".equals(p.obtenerEstado())) {
            JOptionPane.showMessageDialog(this,
                    "No se puede programar cita.\nEl paciente está BLOQUEADO por inasistencias.",
                    "Paciente Bloqueado",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cita c = sistema.programarCita(idPaciente, idMedico, fecha, hora, esp);
        if (c != null) {
            JOptionPane.showMessageDialog(this, "Cita programada: " + c.obtenerIdCita());
            if (parent != null) parent.refreshInfoArea();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al programar la cita. Verifique datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}