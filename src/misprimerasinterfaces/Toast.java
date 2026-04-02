package misprimerasinterfaces;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class Toast extends JWindow {
    private static final long serialVersionUID = 1L;

    public Toast(JFrame parent, String mensaje, Color colorFondo) {
        // Configuramos la ventana
        setLayout(new GridBagLayout());
        getContentPane().setBackground(colorFondo);
        setAlwaysOnTop(true);

        // Mensaje
        JLabel label = new JLabel(mensaje);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(label);

        // Tamaño y forma redondeada
        setSize(300, 50);
        setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));

        // Posicionamiento (Esquina inferior derecha del padre)
        int x = parent.getX() + parent.getWidth() - getWidth() - 20;
        int y = parent.getY() + parent.getHeight() - getHeight() - 50;
        setLocation(x, y);

        // Hilo para mostrar, esperar y desvanecer
        new Thread(() -> {
            try {
                setOpacity(0f);
                setVisible(true);
                
                // Aparecer (Fade in)
                for (float f = 0f; f <= 1f; f += 0.1f) {
                    setOpacity(f);
                    Thread.sleep(20);
                }

                Thread.sleep(2500); // Duración visible

                // Desaparecer (Fade out)
                for (float f = 1f; f >= 0f; f -= 0.1f) {
                    setOpacity(f);
                    Thread.sleep(20);
                }
                
                dispose();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    // Métodos estáticos de ayuda
    public static void exito(JFrame parent, String msg) {
        ReproductorSonidos.tocar("Succes.wav");
        new Toast(parent, "✅ " + msg, new Color(46, 204, 113));
    }

    public static void error(JFrame parent, String msg) {
        ReproductorSonidos.tocar("Error.wav");
        new Toast(parent, "❌ " + msg, new Color(231, 76, 60));
    }
}