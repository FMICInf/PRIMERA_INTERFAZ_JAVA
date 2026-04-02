package misprimerasinterfaces;

import java.io.*;
import java.util.ArrayList;

public class GestorDatos {
    private static final String ARCHIVO = "usuarios.txt";

    // Guarda toda la lista en el archivo de texto
    public static void guardarUsuarios(ArrayList<Usuario> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Usuario u : lista) {
                // Escribimos los campos separados por un símbolo que no usen (punto y coma)
                bw.write(u.getNombre() + ";" + u.getEmail() + ";" + u.getTelefono() + ";" + 
                         u.getGenero() + ";" + u.getPais() + ";" + u.getIntereses());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // Lee el archivo y reconstruye la lista de objetos
    public static ArrayList<Usuario> cargarUsuarios() {
        ArrayList<Usuario> lista = new ArrayList<>();
        File file = new File(ARCHIVO);
        
        if (!file.exists()) return lista; // Si no hay archivo, devolvemos lista vacía

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length >= 6) {
                    lista.add(new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return lista;
    }
}