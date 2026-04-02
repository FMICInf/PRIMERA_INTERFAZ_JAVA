package misprimerasinterfaces;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class Estilizador {
    
    // Colores constantes para usar en toda la App
    public static final Color AZUL_PRIMARIO = new Color(70, 130, 200);
    public static final Color GRIS_FONDO = new Color(245, 245, 245);
    public static final Color BLANCO = Color.WHITE;

    public static void aplicarEstiloBoton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(52, 152, 219)); // Azul original
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Cambia el cursor a la "manito"

        // --- EFECTO HOVER (NUEVO) ---
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            Color colorOriginal = btn.getBackground();

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                colorOriginal = btn.getBackground(); // Guarda el color actual
                btn.setBackground(colorOriginal.brighter()); // Lo aclara un poco
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(colorOriginal); // Restaura el color
            }
        });
    }

    public static void aplicarEstiloCampo(JTextField campo) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 5, 5, 5)
        ));
    }

    public static void aplicarEstiloLabel(JLabel label) {
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(50, 50, 50));
    }
    
    
}