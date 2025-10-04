package gui;

import dto.Medico;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog para registrar médico
 */
public class RegistroMedicoDialog extends JDialog {
    private JTextField tfId;
    private JTextField tfNombre;
    private JTextField tfApellido;
    private JTextField tfEmail;
    private JTextField tfTelefono;
    private JPasswordField pfClave;
    private JComboBox<String> cbEspecialidad;
    private SistemaGestorCitas sistema;
    private Ventana parent;

    public RegistroMedicoDialog(Frame owner, SistemaGestorCitas sistema, Ventana parent) {
        super(owner, "Registrar Médico", true);
        this.sistema = sistema;
        this.parent = parent;
        initComponents();
    }

    private void initComponents() {
        setSize(420, 380);
        setLocationRelativeTo(getParent());
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        tfId = new JTextField(12);
        tfNombre = new JTextField(18);
        tfApellido = new JTextField(18);
        tfEmail = new JTextField(18);
        tfTelefono = new JTextField(12);
        pfClave = new JPasswordField(12);
        cbEspecialidad = new JComboBox<>(sistema.obtenerNombresEspecialidades());

        c.gridx = 0; c.gridy = 0; add(new JLabel("Cédula (ID):"), c);
        c.gridx = 1; add(tfId, c);

        c.gridx = 0; c.gridy = 1; add(new JLabel("Nombre:"), c);
        c.gridx = 1; add(tfNombre, c);

        c.gridx = 0; c.gridy = 2; add(new JLabel("Apellido:"), c);
        c.gridx = 1; add(tfApellido, c);

        c.gridx = 0; c.gridy = 3; add(new JLabel("Email:"), c);
        c.gridx = 1; add(tfEmail, c);

        c.gridx = 0; c.gridy = 4; add(new JLabel("Teléfono:"), c);
        c.gridx = 1; add(tfTelefono, c);

        c.gridx = 0; c.gridy = 5; add(new JLabel("Contraseña:"), c);
        c.gridx = 1; add(pfClave, c);

        c.gridx = 0; c.gridy = 6; add(new JLabel("Especialidad:"), c);
        c.gridx = 1; add(cbEspecialidad, c);

        JPanel p = new JPanel();
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        p.add(btnGuardar);
        p.add(btnCancelar);

        c.gridx = 0; c.gridy = 7; c.gridwidth = 2; add(p, c);

        btnGuardar.addActionListener(e -> guardarMedico());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void guardarMedico() {
        String id = tfId.getText().trim();
        String nombre = tfNombre.getText().trim();
        String apellido = tfApellido.getText().trim();
        String email = tfEmail.getText().trim();
        String telefono = tfTelefono.getText().trim();
        String clave = new String(pfClave.getPassword()).trim();
        String especialidad = (String) cbEspecialidad.getSelectedItem();

        if (id.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete los campos obligatorios",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Medico m = new Medico();
        m.establecerId(id);
        m.establecerNombre(nombre);
        m.establecerApellido(apellido);
        m.establecerEmail(email);
        m.establecerTelefono(telefono);
        m.establecerClave(clave);
        m.establecerEspecialidad(especialidad);
        m.establecerNumeroRegistroMedico("RM-" + id);
        m.establecerEstado("Activo");

        if (!sistema.registrarMedico(m)) {
            JOptionPane.showMessageDialog(this, "No se pudo registrar (ya existe?)",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "Médico registrado correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        if (parent != null) parent.refreshInfoArea();
        dispose();
    }
}