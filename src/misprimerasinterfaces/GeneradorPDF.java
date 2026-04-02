package misprimerasinterfaces;

// Importamos la clase Color de Java estándar (AWT)
import java.awt.Color;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

// Importamos las herramientas de OpenPDF
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

public class GeneradorPDF {

	public static void generarReporte(ArrayList<Usuario> lista, String nombreArchivo) {
	    // Usamos el tamaño A4
	    Document documento = new Document(PageSize.A4);
	    try {
	        PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
	        documento.open();

	        // Título con fuente Helvetica Bold, tamaño 20 y color Negro (de java.awt)
	        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, Color.BLACK);
	        Paragraph titulo = new Paragraph("LISTADO OFICIAL DE USUARIOS", fuenteTitulo);
	        titulo.setAlignment(Element.ALIGN_CENTER);
	        titulo.setSpacingAfter(20);
	        documento.add(titulo);

	        // Tabla de 4 columnas
	        PdfPTable tabla = new PdfPTable(4);
	        tabla.setWidthPercentage(100);
	        
	        // Cabeceras
	        String[] cabeceras = {"Nombre", "Email", "País", "Género"};
	        for (String c : cabeceras) {
	            // Creamos la frase para la celda
	            Phrase frase = new Phrase(c, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.WHITE));
	            PdfPCell cell = new PdfPCell(frase);
	            
	            // Usamos un azul profesional (RGB)
	            cell.setBackgroundColor(new Color(41, 128, 185)); 
	            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	            cell.setPadding(8);
	            tabla.addCell(cell);
	        }

	        // Datos de la lista
	        for (Usuario u : lista) {
	            tabla.addCell(u.getNombre());
	            tabla.addCell(u.getEmail());
	            tabla.addCell(u.getPais());
	            tabla.addCell(u.getGenero());
	        }

	        documento.add(tabla);
	        documento.close();

	        // Abrir el archivo automáticamente
	        File file = new File(nombreArchivo);
	        if (Desktop.isDesktopSupported()) {
	            Desktop.getDesktop().open(file);
	        }

	    } catch (Exception e) {
	        // Si sale un error de Bouncy Castle, aquí lo verás en consola
	        e.printStackTrace();
	    }
	}
}