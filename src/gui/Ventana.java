package gui;

import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

/**
 * Ventana principal
 */
public class Ventana extends JFrame {
    private SistemaGestorCitas sistema;
    private JTextArea mensajesTxt;

    public Ventana() {
        this.sistema = new SistemaGestorCitas();
        iniciarComponentes();
        refreshInfoArea();
    }

    private void iniciarComponentes() {
        setTitle("Sistema de Gestión Médica");
        setSize(700, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JLabel titulo = new JLabel("Sistema de Gestión Médica", SwingConstants.CENTER);
        titulo.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(titulo, BorderLayout.NORTH);

        // Panel central con mensajes
        mensajesTxt = new JTextArea();
        mensajesTxt.setEditable(false);
        mensajesTxt.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        add(new JScrollPane(mensajesTxt), BorderLayout.CENTER);

        // Panel botones a la derecha
        JPanel panelBtns = new JPanel();
        panelBtns.setLayout(new GridLayout(0, 1, 6, 6));

        JButton btnGuardarArchivo = new JButton("Guardar en Archivo");
        JButton btnRegistrarMedico = new JButton("Registrar Médico");
        JButton btnRegistrarPaciente = new JButton("Registrar Paciente");
        JButton btnGestionarPacientes = new JButton("Gestionar Pacientes");
        JButton btnProgramarCita = new JButton("Programar Cita");
        JButton btnLogin = new JButton("Login Médico");
        JButton btnSalir = new JButton("Salir");

        panelBtns.add(btnGuardarArchivo);
        panelBtns.add(btnRegistrarMedico);
        panelBtns.add(btnRegistrarPaciente);
        panelBtns.add(btnGestionarPacientes);
        panelBtns.add(btnProgramarCita);
        panelBtns.add(btnLogin);
        panelBtns.add(btnSalir);

        add(panelBtns, BorderLayout.EAST);

        // Listeners
        btnGuardarArchivo.addActionListener(e -> guardarEnArchivo());

        btnRegistrarMedico.addActionListener(e -> {
            RegistroMedicoDialog dlg = new RegistroMedicoDialog(this, sistema, this);
            dlg.setVisible(true);
        });

        btnRegistrarPaciente.addActionListener(e -> {
            RegistroPacienteDialog dlg = new RegistroPacienteDialog(this, sistema, this);
            dlg.setVisible(true);
        });

        btnGestionarPacientes.addActionListener(e -> {
            PacientesDialog dlg = new PacientesDialog(this, sistema, Arrays.asList(sistema.obtenerPacientesArray()));
            dlg.setVisible(true);
        });

        btnProgramarCita.addActionListener(e -> {
            ProgramarCitaDialog dlg = new ProgramarCitaDialog(this, sistema, this);
            dlg.setVisible(true);
        });

        btnLogin.addActionListener(e -> {
            LoginDialog dlg = new LoginDialog(this, sistema);
            dlg.setVisible(true);
        });

        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void guardarEnArchivo() {
        boolean exito = sistema.guardarEnArchivo();
        if (exito) {
            JOptionPane.showMessageDialog(this,
                    "Datos guardados correctamente en:\n- sistema_datos.txt\n- sistema_datos.dat",
                    "Guardado Exitoso",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Error al guardar los datos en archivo",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
        refreshInfoArea();
    }

    public void refreshInfoArea() {
        StringBuilder sb = new StringBuilder();
        sb.append(sistema.obtenerInformacionSistema()).append("\n\n");
        sb.append("DATOS REGISTRO:\n");
        String creds = sistema.obtenerResumenMedicosCredenciales();
        sb.append(creds.isEmpty() ? "No hay médicos de prueba\n" : creds).append("\n");
        mensajesTxt.setText(sb.toString());
        mensajesTxt.setCaretPosition(0);
    }
}