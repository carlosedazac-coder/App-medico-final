package gui;

import dto.Medico;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;

/**
 * Login para médicos
 */
public class LoginDialog extends JDialog {
    private JTextField tfCedula;
    private JPasswordField pfClave;
    private SistemaGestorCitas sistema;
    private Ventana parent;

    public LoginDialog(Frame owner, SistemaGestorCitas sistema) {
        super(owner, "Login Médico", true);
        this.parent = (Ventana) owner;
        this.sistema = sistema;
        initComponents();
    }

    private void initComponents() {
        setSize(360, 200);
        setLocationRelativeTo(getParent());
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel lCedula = new JLabel("Cédula:");
        JLabel lClave = new JLabel("Contraseña:");
        tfCedula = new JTextField(14);
        pfClave = new JPasswordField(14);

        c.gridx = 0; c.gridy = 0; add(lCedula, c);
        c.gridx = 1; add(tfCedula, c);

        c.gridx = 0; c.gridy = 1; add(lClave, c);
        c.gridx = 1; add(pfClave, c);

        JPanel pBtns = new JPanel();
        JButton btnEntrar = new JButton("Entrar");
        JButton btnCancelar = new JButton("Cancelar");
        pBtns.add(btnEntrar);
        pBtns.add(btnCancelar);

        c.gridx = 0; c.gridy = 2; c.gridwidth = 2; add(pBtns, c);

        btnEntrar.addActionListener(e -> intentarLogin());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void intentarLogin() {
        String cedula = tfCedula.getText().trim();
        String clave = new String(pfClave.getPassword()).trim();

        if (cedula.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese cédula y contraseña");
            return;
        }

        Medico med = sistema.autenticarMedico(cedula, clave);
        if (med != null) {
            JOptionPane.showMessageDialog(this, "Login exitoso. Bienvenido " +
                    med.obtenerNombreCompleto());
            CitasDialog cd = new CitasDialog(this, sistema, med);
            cd.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Cédula o contraseña incorrecta",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}