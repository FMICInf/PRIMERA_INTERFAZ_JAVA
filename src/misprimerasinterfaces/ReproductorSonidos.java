package misprimerasinterfaces;

import javax.sound.sampled.*;
import java.io.File;

public class ReproductorSonidos {

    public static void tocar(String nombreArchivo) {
        // Usamos un hilo para que el sonido no interrumpa la interfaz gráfica
        new Thread(() -> {
            try {
                File file = new File(nombreArchivo);
                if (!file.exists()) {
                    System.out.println("Archivo no encontrado: " + nombreArchivo);
                    return;
                }

                AudioInputStream stream = AudioSystem.getAudioInputStream(file);
                Clip clip = AudioSystem.getClip();
                clip.open(stream);
                clip.start();

                // Esperamos a que termine el sonido para cerrar el clip y liberar memoria
                clip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) {
                        clip.close();
                    }
                });

            } catch (Exception e) {
                System.err.println("Error al reproducir: " + e.getMessage());
            }
        }).start();
    }
}