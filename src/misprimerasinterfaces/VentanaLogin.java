package misprimerasinterfaces;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VentanaLogin extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField txtUsuario;
    private JPasswordField txtClave; 

    public VentanaLogin(ArrayList<Usuario> lista) {
        setTitle("Acceso Administrativo");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Estilizador.GRIS_FONDO);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Componentes
        JLabel lblUser = new JLabel("Usuario:");
        txtUsuario = new JTextField(15);
        JLabel lblPass = new JLabel("Contraseña:");
        txtClave = new JPasswordField(15);
        
        JButton btnEntrar = new JButton("Iniciar Sesión");
        Estilizador.aplicarEstiloBoton(btnEntrar);

        // Estilos
        Estilizador.aplicarEstiloLabel(lblUser);
        Estilizador.aplicarEstiloLabel(lblPass);
        Estilizador.aplicarEstiloCampo(txtUsuario);
        Estilizador.aplicarEstiloCampo(txtClave);

        // Posicionamiento
        gbc.gridx = 0; gbc.gridy = 0; panel.add(lblUser, gbc);
        gbc.gridx = 1; panel.add(txtUsuario, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(lblPass, gbc);
        gbc.gridx = 1; panel.add(txtClave, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(btnEntrar, gbc);

        // Lógica de acceso con INTEGRACIÓN DE SONIDO
        btnEntrar.addActionListener(e -> {
            String user = txtUsuario.getText();
            String pass = new String(txtClave.getPassword()); 

            if (user.equals("admin") && pass.equals("1234")) {
                // REPRODUCIR SONIDO DE ÉXITO
                ReproductorSonidos.tocar("Succes.wav"); 
                
                new VentanaAdmin(lista).setVisible(true);
                this.dispose(); 
            } else {
                // REPRODUCIR SONIDO DE ERROR
                ReproductorSonidos.tocar("Error.wav"); 
                
                JOptionPane.showMessageDialog(this, "Usuario o Clave incorrectos", "Error de Acceso", JOptionPane.ERROR_MESSAGE);
                
                // Opcional: Limpiar clave para reintentar
                txtClave.setText("");
                txtClave.requestFocus();
            }
        });

        add(panel);
    }
}