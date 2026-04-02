package misprimerasinterfaces;

import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainApp {
    // La base de datos central cargada desde el archivo .txt
    private static ArrayList<Usuario> baseDeDatos = GestorDatos.cargarUsuarios();

    public static void main(String[] args) {
        // Configuramos el LookAndFeel para que se vea moderno en Windows


        // Ventana de menú principal
        JFrame menuPrincipal = new JFrame("Acceso al Sistema");
        menuPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuPrincipal.setSize(450, 400); // Un poco más alta para que respire el diseño
        menuPrincipal.setLocationRelativeTo(null);

        // Panel con diseño de rejilla
        JPanel panel = new JPanel(new GridLayout(3, 1, 20, 20));
        panel.setBorder(new EmptyBorder(40, 60, 40, 60));
        panel.setBackground(Estilizador.GRIS_FONDO);

        JLabel titulo = new JLabel("Seleccione su Perfil", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        Estilizador.aplicarEstiloLabel(titulo);

        JButton btnUsuario = new JButton("👤 Perfil Usuario (Registro)");
        JButton btnAdmin = new JButton("🔑 Perfil Administrador");

        // Estética personalizada
        Estilizador.aplicarEstiloBoton(btnUsuario);
        Estilizador.aplicarEstiloBoton(btnAdmin);
        
        // Color diferenciador para el Admin
        btnAdmin.setBackground(new Color(44, 62, 80)); 

        // --- ACCIONES CON INTEGRACIÓN DE SONIDO ---
        
        // 1. Botón Usuario
        btnUsuario.addActionListener(e -> {
            ReproductorSonidos.tocar("Select.wav"); // <--- Feedback al entrar
            new VentanaUsuario(baseDeDatos).setVisible(true);
        });

        // 2. Botón Admin (Llama al Login)
        btnAdmin.addActionListener(e -> {
            ReproductorSonidos.tocar("Select.wav"); // <--- Feedback al entrar
            new VentanaLogin(baseDeDatos).setVisible(true);
        });

        // Montaje
        panel.add(titulo);
        panel.add(btnUsuario);
        panel.add(btnAdmin);

        menuPrincipal.add(panel);
        menuPrincipal.setVisible(true);
    }
}