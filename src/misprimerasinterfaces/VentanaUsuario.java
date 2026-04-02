package misprimerasinterfaces;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class VentanaUsuario extends JFrame {
    private static final long serialVersionUID = 1L;
    private Usuario usuarioAEditar = null;

    private JTextField txtNombre, txtEmail, txtTel;
    private JRadioButton rbMasc, rbFem, rbOtro;
    private JComboBox<String> cbPais;
    private JCheckBox chkDeporte, chkMusica, chkTec;

    public VentanaUsuario(ArrayList<Usuario> listaCompartida) {
        this(listaCompartida, null);
    }

    public VentanaUsuario(ArrayList<Usuario> listaCompartida, Usuario usuario) {
        this.usuarioAEditar = usuario;
        
        setTitle(usuario == null ? "Registro de Nuevo Usuario" : "Modificar Datos de Usuario");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Estilizador.GRIS_FONDO);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // --- INICIALIZACIÓN ---
        txtNombre = new JTextField(20);
        txtEmail = new JTextField(20);
        txtTel = new JTextField(20);

        rbMasc = new JRadioButton("Masculino");
        rbFem = new JRadioButton("Femenino");
        rbOtro = new JRadioButton("Otro");
        ButtonGroup grupoGenero = new ButtonGroup();
        grupoGenero.add(rbMasc); grupoGenero.add(rbFem); grupoGenero.add(rbOtro);
        
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelGenero.setOpaque(false);
        panelGenero.add(rbMasc); panelGenero.add(rbFem); panelGenero.add(rbOtro);

        String[] paises = {"Selecciona...", "Chile", "Argentina", "México", "España", "Colombia", "Otro"};
        cbPais = new JComboBox<>(paises);

        chkDeporte = new JCheckBox("Deporte");
        chkMusica = new JCheckBox("Música");
        chkTec = new JCheckBox("Tecnología");
        
        JPanel panelIntereses = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelIntereses.setOpaque(false);
        panelIntereses.add(chkDeporte); panelIntereses.add(chkMusica); panelIntereses.add(chkTec);

        JButton btnAccion = new JButton(usuario == null ? "Registrar" : "Guardar Cambios");
        JButton btnLimpiar = new JButton("Limpiar");

        // --- ESTILOS ---
        Estilizador.aplicarEstiloCampo(txtNombre);
        Estilizador.aplicarEstiloCampo(txtEmail);
        Estilizador.aplicarEstiloCampo(txtTel);
        Estilizador.aplicarEstiloBoton(btnAccion);
        Estilizador.aplicarEstiloBoton(btnLimpiar);
        btnLimpiar.setBackground(new Color(100, 100, 100));

        // --- SONIDOS DE INTERACCIÓN (SELECT) ---
        cbPais.addActionListener(e -> ReproductorSonidos.tocar("Select.wav"));
        ActionListener clickSonido = e -> ReproductorSonidos.tocar("Select.wav");
        rbMasc.addActionListener(clickSonido); rbFem.addActionListener(clickSonido); rbOtro.addActionListener(clickSonido);
        chkDeporte.addActionListener(clickSonido); chkMusica.addActionListener(clickSonido); chkTec.addActionListener(clickSonido);

        // --- CARGAR DATOS SI ES EDICIÓN ---
        if (usuario != null) {
            txtNombre.setText(usuario.getNombre());
            txtEmail.setText(usuario.getEmail());
            txtTel.setText(usuario.getTelefono());
            cbPais.setSelectedItem(usuario.getPais());
            if (usuario.getGenero().startsWith("Masc")) rbMasc.setSelected(true);
            else if (usuario.getGenero().startsWith("Fem")) rbFem.setSelected(true);
            else rbOtro.setSelected(true);
            if (usuario.getIntereses().contains("Deporte")) chkDeporte.setSelected(true);
            if (usuario.getIntereses().contains("Música")) chkMusica.setSelected(true);
            if (usuario.getIntereses().contains("Tecnología")) chkTec.setSelected(true);
        }

        // --- MONTAJE ---
        agregarFila(panel, new JLabel("Nombre:"), txtNombre, gbc, 0);
        agregarFila(panel, new JLabel("Email:"), txtEmail, gbc, 1);
        agregarFila(panel, new JLabel("Teléfono:"), txtTel, gbc, 2);
        agregarFila(panel, new JLabel("Género:"), panelGenero, gbc, 3);
        agregarFila(panel, new JLabel("País:"), cbPais, gbc, 4);
        agregarFila(panel, new JLabel("Intereses:"), panelIntereses, gbc, 5);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JPanel pBotones = new JPanel(); pBotones.setOpaque(false);
        pBotones.add(btnAccion); pBotones.add(btnLimpiar);
        panel.add(pBotones, gbc);

        // --- LÓGICA GUARDAR (AHORA CON TOAST) ---
        btnAccion.addActionListener(e -> {
            String nom = txtNombre.getText().trim();
            String mail = txtEmail.getText().trim();
            String tel = txtTel.getText().trim();
            String pais = (String) cbPais.getSelectedItem();

            if (!validarDatos(nom, mail, tel, pais)) {
                // El sonido de error ya está incluido dentro de Toast.error
                return; 
            }

            String gen = rbMasc.isSelected() ? "Masculino" : (rbFem.isSelected() ? "Femenino" : "Otro");
            String intrs = (chkDeporte.isSelected() ? "Deporte " : "") + 
                           (chkMusica.isSelected() ? "Música " : "") + 
                           (chkTec.isSelected() ? "Tecnología" : "");
            
            if (usuarioAEditar != null) {
                usuarioAEditar.setNombre(nom);
                usuarioAEditar.setEmail(mail);
                usuarioAEditar.setTelefono(tel);
                usuarioAEditar.setGenero(gen);
                usuarioAEditar.setPais(pais);
                usuarioAEditar.setIntereses(intrs);
                Toast.exito(this, "Datos actualizados");
            } else {
                Usuario nuevo = new Usuario(nom, mail, tel, gen, pais, intrs);
                listaCompartida.add(nuevo);
                Toast.exito(this, "Usuario registrado");
            }
            
            GestorDatos.guardarUsuarios(listaCompartida); 
            
            // Pausa breve para que se vea el Toast antes de cerrar
            Timer timer = new Timer(800, ev -> dispose());
            timer.setRepeats(false);
            timer.start();
        });

        btnLimpiar.addActionListener(e -> {
            ReproductorSonidos.tocar("Select.wav");
            txtNombre.setText(""); txtEmail.setText(""); txtTel.setText("");
            grupoGenero.clearSelection();
            cbPais.setSelectedIndex(0);
            chkDeporte.setSelected(false); chkMusica.setSelected(false); chkTec.setSelected(false);
        });

        add(panel);
    }

    private boolean validarDatos(String nom, String mail, String tel, String pais) {
        if (nom.isEmpty() || mail.isEmpty() || tel.isEmpty()) {
            Toast.error(this, "Campos vacíos");
            return false;
        }
        if (!mail.contains("@") || !mail.contains(".")) {
            Toast.error(this, "Email no válido");
            return false;
        }
        if (!tel.matches("\\d{7,15}")) {
            Toast.error(this, "Teléfono inválido");
            return false;
        }
        if (pais.equals("Selecciona...")) {
            Toast.error(this, "Selecciona un país");
            return false;
        }
        if (!rbMasc.isSelected() && !rbFem.isSelected() && !rbOtro.isSelected()) {
            Toast.error(this, "Selecciona género");
            return false;
        }
        return true;
    }

    private void agregarFila(JPanel p, JLabel lbl, Component comp, GridBagConstraints gbc, int fila) {
        Estilizador.aplicarEstiloLabel(lbl);
        gbc.gridy = fila; gbc.gridx = 0; p.add(lbl, gbc);
        gbc.gridx = 1; p.add(comp, gbc);
    }
}