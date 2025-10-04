package gui;

import dto.Paciente;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog para registrar paciente
 */
public class RegistroPacienteDialog extends JDialog {
    private JTextField tfNombre, tfApellido, tfCedula, tfEdad, tfEmail, tfTelefono, tfTipoSangre, tfContacto;
    private JButton btnRegistrar, btnCancelar;
    private SistemaGestorCitas sistema;
    private Ventana parent;

    public RegistroPacienteDialog(Frame owner, SistemaGestorCitas sistema, Ventana parent) {
        super(owner, "Registrar Paciente", true);
        this.sistema = sistema;
        this.parent = parent;
        initComponents();
    }

    private void initComponents() {
        setSize(420, 400);
        setLocationRelativeTo(getParent());
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        tfNombre = new JTextField(16);
        tfApellido = new JTextField(16);
        tfCedula = new JTextField(12);
        tfEdad = new JTextField(6);
        tfEmail = new JTextField(16);
        tfTelefono = new JTextField(12);
        tfTipoSangre = new JTextField(6);
        tfContacto = new JTextField(12);

        c.gridx = 0; c.gridy = 0; add(new JLabel("Nombre:"), c);
        c.gridx = 1; add(tfNombre, c);

        c.gridx = 0; c.gridy = 1; add(new JLabel("Apellido:"), c);
        c.gridx = 1; add(tfApellido, c);

        c.gridx = 0; c.gridy = 2; add(new JLabel("Cédula:"), c);
        c.gridx = 1; add(tfCedula, c);

        c.gridx = 0; c.gridy = 3; add(new JLabel("Edad:"), c);
        c.gridx = 1; add(tfEdad, c);

        c.gridx = 0; c.gridy = 4; add(new JLabel("Email:"), c);
        c.gridx = 1; add(tfEmail, c);

        c.gridx = 0; c.gridy = 5; add(new JLabel("Teléfono:"), c);
        c.gridx = 1; add(tfTelefono, c);

        c.gridx = 0; c.gridy = 6; add(new JLabel("Tipo sangre:"), c);
        c.gridx = 1; add(tfTipoSangre, c);

        c.gridx = 0; c.gridy = 7; add(new JLabel("Contacto emergencia:"), c);
        c.gridx = 1; add(tfContacto, c);

        JPanel p = new JPanel();
        btnRegistrar = new JButton("Registrar");
        btnCancelar = new JButton("Cancelar");
        p.add(btnRegistrar);
        p.add(btnCancelar);

        c.gridx = 0; c.gridy = 8; c.gridwidth = 2; add(p, c);

        btnRegistrar.addActionListener(e -> registrarPaciente());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void registrarPaciente() {
        String nombre = tfNombre.getText().trim();
        String apellido = tfApellido.getText().trim();
        String cedula = tfCedula.getText().trim();
        String edadStr = tfEdad.getText().trim();
        String email = tfEmail.getText().trim();
        String telefono = tfTelefono.getText().trim();
        String tipoSangre = tfTipoSangre.getText().trim();
        String contacto = tfContacto.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty() || cedula.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete nombre, apellido y cédula",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int edad = 0;
        if (!edadStr.isEmpty()) {
            try {
                edad = Integer.parseInt(edadStr);
                if (edad < 0 || edad > 120) {
                    JOptionPane.showMessageDialog(this, "Edad inválida (0-120)",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Edad debe ser un número",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        Paciente p = new Paciente();
        p.establecerId(cedula);
        p.establecerNombre(nombre);
        p.establecerApellido(apellido);
        p.establecerEdad(edad);
        p.establecerEmail(email);
        p.establecerTelefono(telefono);
        p.establecerTipoSangre(tipoSangre);
        p.establecerContactoEmergencia(contacto);
        p.establecerInasistencias(0);
        p.establecerEstado("Activo");

        boolean ok = sistema.registrarPaciente(p);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Paciente registrado correctamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            if (parent != null) parent.refreshInfoArea();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error: paciente ya existe o datos inválidos",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}