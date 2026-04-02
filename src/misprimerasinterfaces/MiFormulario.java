package misprimerasinterfaces;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;

public class MiFormulario {
    // Lista para guardar los registros (se comparte entre todos los eventos)
    private static ArrayList<String> listaRegistros = new ArrayList<>();

    
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Mi Formulario - Etapa 5");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(600, 650);
        ventana.setMinimumSize(new Dimension(550, 600));
        ventana.setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        Dimension fieldSize = new Dimension(250, 30);
        Dimension comboSize = new Dimension(250, 30);
        
        // ---------- Nombre ----------
        JLabel labelNombre = new JLabel("Nombre:");
        labelNombre.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(labelNombre, gbc);
        
        JTextField campoNombre = new JTextField();
        campoNombre.setFont(fieldFont);
        campoNombre.setPreferredSize(fieldSize);
        campoNombre.setMinimumSize(fieldSize);
        campoNombre.setMaximumSize(fieldSize);
        campoNombre.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(180,180,180)), new EmptyBorder(5,5,5,5)));
        gbc.gridx = 1;
        panel.add(campoNombre, gbc);
        
        // ---------- Email ----------
        JLabel labelEmail = new JLabel("Email:");
        labelEmail.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(labelEmail, gbc);
        
        JTextField campoEmail = new JTextField();
        campoEmail.setFont(fieldFont);
        campoEmail.setPreferredSize(fieldSize);
        campoEmail.setMinimumSize(fieldSize);
        campoEmail.setMaximumSize(fieldSize);
        campoEmail.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(180,180,180)), new EmptyBorder(5,5,5,5)));
        gbc.gridx = 1;
        panel.add(campoEmail, gbc);
        
        // ---------- Teléfono ----------
        JLabel labelTelefono = new JLabel("Teléfono:");
        labelTelefono.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(labelTelefono, gbc);
        
        JTextField campoTelefono = new JTextField();
        campoTelefono.setFont(fieldFont);
        campoTelefono.setPreferredSize(fieldSize);
        campoTelefono.setMinimumSize(fieldSize);
        campoTelefono.setMaximumSize(fieldSize);
        campoTelefono.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(180,180,180)), new EmptyBorder(5,5,5,5)));
        gbc.gridx = 1;
        panel.add(campoTelefono, gbc);
        
        // ---------- Género ----------
        JLabel labelGenero = new JLabel("Género:");
        labelGenero.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(labelGenero, gbc);
        
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelGenero.setBackground(panel.getBackground());
        
        JRadioButton radioMasc = new JRadioButton("Masculino");
        JRadioButton radioFem = new JRadioButton("Femenino");
        JRadioButton radioOtro = new JRadioButton("Otro");
        radioMasc.setFont(fieldFont);
        radioFem.setFont(fieldFont);
        radioOtro.setFont(fieldFont);
        
        ButtonGroup grupoGenero = new ButtonGroup();
        grupoGenero.add(radioMasc);
        grupoGenero.add(radioFem);
        grupoGenero.add(radioOtro);
        
        panelGenero.add(radioMasc);
        panelGenero.add(radioFem);
        panelGenero.add(radioOtro);
        
        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(panelGenero, gbc);
        
        // ---------- País ----------
        JLabel labelPais = new JLabel("País:");
        labelPais.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(labelPais, gbc);
        
        String[] paises = {"Selecciona...", "Argentina", "Chile", "Colombia", "España", "México", "Perú", "Uruguay", "Venezuela", "Otro"};
        JComboBox<String> comboPais = new JComboBox<>(paises);
        comboPais.setFont(fieldFont);
        comboPais.setPreferredSize(comboSize);
        comboPais.setMinimumSize(comboSize);
        comboPais.setMaximumSize(comboSize);
        comboPais.setBackground(Color.WHITE);
        gbc.gridx = 1; gbc.gridy = 4;
        panel.add(comboPais, gbc);
        
        // ---------- Intereses ----------
        JLabel labelIntereses = new JLabel("Intereses:");
        labelIntereses.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(labelIntereses, gbc);
        
        JPanel panelIntereses = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        panelIntereses.setBackground(panel.getBackground());
        
        JCheckBox checkDeporte = new JCheckBox("Deporte");
        JCheckBox checkMusica = new JCheckBox("Música");
        JCheckBox checkTecnologia = new JCheckBox("Tecnología");
        JCheckBox checkLectura = new JCheckBox("Lectura");
        
        checkDeporte.setFont(fieldFont);
        checkMusica.setFont(fieldFont);
        checkTecnologia.setFont(fieldFont);
        checkLectura.setFont(fieldFont);
        
        panelIntereses.add(checkDeporte);
        panelIntereses.add(checkMusica);
        panelIntereses.add(checkTecnologia);
        panelIntereses.add(checkLectura);
        
        gbc.gridx = 1; gbc.gridy = 5;
        panel.add(panelIntereses, gbc);
        
        // ---------- Panel de Botones (ahora con 3 botones) ----------
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotones.setBackground(panel.getBackground());
        
        JButton botonRegistrar = new JButton("Registrar");
        JButton botonLimpiar = new JButton("Limpiar");
        JButton botonVerRegistros = new JButton("Ver registros");
        
        // Estilo común para botones
        for (JButton btn : new JButton[]{botonRegistrar, botonLimpiar, botonVerRegistros}) {
            btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btn.setBackground(new Color(70, 130, 200));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(new EmptyBorder(8, 20, 8, 20));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        botonLimpiar.setBackground(new Color(100, 100, 100));
        botonVerRegistros.setBackground(new Color(60, 120, 80)); // verde oscuro
        
        panelBotones.add(botonRegistrar);
        panelBotones.add(botonLimpiar);
        panelBotones.add(botonVerRegistros);
        
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(panelBotones, gbc);
        
        // ---------- Mensaje de estado ----------
        JLabel mensaje = new JLabel("Completa los campos correctamente");
        mensaje.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        mensaje.setForeground(new Color(80,80,80));
        gbc.gridy = 7;
        gbc.insets = new Insets(15,8,8,8);
        panel.add(mensaje, gbc);
        
        // ---------- Funciones de validación ----------
        java.util.function.Predicate<String> esEmailValido = (email) -> {
            if (email == null || email.isEmpty()) return false;
            int arrobaPos = email.indexOf('@');
            if (arrobaPos < 0 || arrobaPos == 0) return false;
            int puntoPos = email.indexOf('.', arrobaPos);
            return puntoPos > arrobaPos + 1 && puntoPos < email.length() - 1;
        };
        
        java.util.function.Predicate<String> esTelefonoValido = (telefono) -> {
            if (telefono == null || telefono.isEmpty()) return false;
            return telefono.matches("\\d{7,15}");
        };
        
        // ---------- Acción Registrar (con guardado en lista) ----------
        botonRegistrar.addActionListener(e -> {
            String nombre = campoNombre.getText().trim();
            String email = campoEmail.getText().trim();
            String telefono = campoTelefono.getText().trim();
            String genero = "";
            if (radioMasc.isSelected()) genero = "Masculino";
            else if (radioFem.isSelected()) genero = "Femenino";
            else if (radioOtro.isSelected()) genero = "Otro";
            else genero = "No especificado";
            
            String pais = (String) comboPais.getSelectedItem();
            if (pais.equals("Selecciona...")) pais = "No seleccionado";
            
            StringBuilder intereses = new StringBuilder();
            if (checkDeporte.isSelected()) intereses.append("Deporte ");
            if (checkMusica.isSelected()) intereses.append("Música ");
            if (checkTecnologia.isSelected()) intereses.append("Tecnología ");
            if (checkLectura.isSelected()) intereses.append("Lectura ");
            String interesesStr = intereses.length() == 0 ? "Ninguno" : intereses.toString().trim();
            
            // Validaciones
            if (nombre.isEmpty()) {
                mensaje.setText("❌ El nombre es obligatorio");
                mensaje.setForeground(Color.RED);
                return;
            }
            if (!esEmailValido.test(email)) {
                mensaje.setText("❌ Email inválido (debe contener @ y un punto después)");
                mensaje.setForeground(Color.RED);
                return;
            }
            if (!esTelefonoValido.test(telefono)) {
                mensaje.setText("❌ Teléfono inválido (solo números, mínimo 7 dígitos)");
                mensaje.setForeground(Color.RED);
                return;
            }
            
            // Construir línea de registro
            String registro = nombre + " | " + email + " | " + telefono + " | " + genero + " | " + pais + " | " + interesesStr;
            
            // Guardar en la lista
            listaRegistros.add(registro);
            
            // Mostrar mensaje de éxito
            mensaje.setText("✅ Registrado correctamente. Total registros: " + listaRegistros.size());
            mensaje.setForeground(new Color(0,100,0));
            
            // Opcional: limpiar campos después de registrar (para facilitar ingreso múltiple)
            // Si prefieres no limpiar, comenta las siguientes líneas:
            campoNombre.setText("");
            campoEmail.setText("");
            campoTelefono.setText("");
            grupoGenero.clearSelection();
            comboPais.setSelectedIndex(0);
            checkDeporte.setSelected(false);
            checkMusica.setSelected(false);
            checkTecnologia.setSelected(false);
            checkLectura.setSelected(false);
        });
        
        // ---------- Acción Limpiar (solo limpia formulario, no borra lista) ----------
        botonLimpiar.addActionListener(e -> {
            campoNombre.setText("");
            campoEmail.setText("");
            campoTelefono.setText("");
            grupoGenero.clearSelection();
            comboPais.setSelectedIndex(0);
            checkDeporte.setSelected(false);
            checkMusica.setSelected(false);
            checkTecnologia.setSelected(false);
            checkLectura.setSelected(false);
            mensaje.setText("Campos limpiados");
            mensaje.setForeground(new Color(80,80,80));
        });
        
        // ---------- Acción Ver Registros (abre una ventana con JTextArea) ----------
        botonVerRegistros.addActionListener(e -> {
            // Crear un diálogo (ventana secundaria)
            JDialog dialog = new JDialog(ventana, "Lista de registros", true);
            dialog.setSize(500, 400);
            dialog.setLocationRelativeTo(ventana);
            
            JTextArea areaTexto = new JTextArea();
            areaTexto.setEditable(false);
            areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));
            areaTexto.setBorder(new EmptyBorder(10,10,10,10));
            
            if (listaRegistros.isEmpty()) {
                areaTexto.setText("No hay registros aún.\nComplete el formulario y presione 'Registrar'.");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("=== REGISTROS GUARDADOS ===\n\n");
                for (int i = 0; i < listaRegistros.size(); i++) {
                    sb.append(i+1).append(". ").append(listaRegistros.get(i)).append("\n");
                }
                areaTexto.setText(sb.toString());
            }
            
            JScrollPane scroll = new JScrollPane(areaTexto);
            scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            dialog.add(scroll);
            dialog.setVisible(true);
        });
        
        ventana.add(panel);
        ventana.setVisible(true);
    }
}