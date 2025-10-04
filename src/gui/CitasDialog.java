package gui;

import dto.Cita;
import dto.Medico;
import dto.Paciente;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;

/**
 * Diálogo que muestra las citas del médico
 */
public class CitasDialog extends JDialog {
    private JTextArea taCitas;
    private SistemaGestorCitas sistema;
    private Medico medico;

    public CitasDialog(Dialog owner, SistemaGestorCitas sistema, Medico medico) {
        super(owner, "Citas del médico", true);
        this.sistema = sistema;
        this.medico = medico;
        initComponents();
        cargarCitasHoy();
    }

    private void initComponents() {
        setSize(650, 450);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(8, 8));

        JLabel titulo = new JLabel("Citas de: " + medico.obtenerNombreCompleto(), SwingConstants.CENTER);
        titulo.setFont(new Font("Tahoma", Font.BOLD, 14));
        add(titulo, BorderLayout.NORTH);

        taCitas = new JTextArea();
        taCitas.setEditable(false);
        taCitas.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        taCitas.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(taCitas), BorderLayout.CENTER);

        JPanel p = new JPanel();
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        p.add(btnCerrar);
        add(p, BorderLayout.SOUTH);
    }

    private void cargarCitasHoy() {
        String fechaHoy = "25/10/2024";
        Cita[] citasHoy = sistema.obtenerCitasPorMedicoYFecha(medico.obtenerId(), fechaHoy);

        StringBuilder sb = new StringBuilder();

        sb.append("═".repeat(60)).append("\n");
        sb.append("         AGENDA DEL DÍA: ").append(fechaHoy).append("\n");
        sb.append("         Médico: Dr. ").append(medico.obtenerNombreCompleto()).append("\n");
        sb.append("═".repeat(60)).append("\n\n");

        if (citasHoy == null || citasHoy.length == 0) {
            sb.append("   No hay citas programadas para este día.\n\n");
        } else {
            for (int i = 0; i < citasHoy.length; i++) {
                Cita cita = citasHoy[i];

                Paciente paciente = sistema.buscarPacientePorId(cita.obtenerIdPaciente());
                String nombrePaciente = paciente != null ? paciente.obtenerNombreCompleto() : "Desconocido";
                int edadPaciente = paciente != null ? paciente.obtenerEdad() : 0;

                sb.append("┌─ CITA #").append(i + 1).append(" ").append("─".repeat(50)).append("\n");
                sb.append("│\n");
                sb.append("│  🕐 HORA:         ").append(cita.obtenerHoraCita()).append("\n");
                sb.append("│\n");
                sb.append("│  👤 PACIENTE:     ").append(nombrePaciente);
                if (edadPaciente > 0) {
                    sb.append(" (").append(edadPaciente).append(" años)");
                }
                sb.append("\n");
                sb.append("│     ID:           ").append(cita.obtenerIdPaciente()).append("\n");
                sb.append("│\n");
                sb.append("│  🏥 ESPECIALIDAD: ").append(cita.obtenerEspecialidad()).append("\n");
                sb.append("│\n");
                sb.append("│  📋 ESTADO:       ").append(formatearEstado(cita.obtenerEstado())).append("\n");
                sb.append("│\n");
                sb.append("└").append("─".repeat(58)).append("\n\n");
            }
        }

        sb.append("═".repeat(60)).append("\n");
        sb.append("   Total de citas: ").append(citasHoy != null ? citasHoy.length : 0).append("\n");
        sb.append("═".repeat(60)).append("\n");

        taCitas.setText(sb.toString());
        taCitas.setCaretPosition(0);
    }

    private String formatearEstado(String estado) {
        if (estado == null) return "Desconocido";
        switch (estado) {
            case "Programada": return "✓ Programada";
            case "Atendida": return "✓ Atendida";
            case "Inasistencia": return "✗ Inasistencia";
            default: return estado;
        }
    }
}