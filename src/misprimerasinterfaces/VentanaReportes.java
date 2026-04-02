package misprimerasinterfaces;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// IMPORTANTE: Estos imports solo funcionarán si añadiste los JARs correctamente
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

public class VentanaReportes extends JFrame {
    private static final long serialVersionUID = 1L;

    public VentanaReportes(ArrayList<Usuario> lista) {
        setTitle("Reporte Estadístico - Gráfico de Torta");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 1. Crear el conjunto de datos (Dataset)
        DefaultPieDataset dataset = new DefaultPieDataset();
        
        // Contamos cuántos usuarios hay por país
        Map<String, Integer> conteoPaises = new HashMap<>();
        for (Usuario u : lista) {
            String p = u.getPais();
            conteoPaises.put(p, conteoPaises.getOrDefault(p, 0) + 1);
        }

        // Pasamos los datos del mapa al dataset del gráfico
        for (Map.Entry<String, Integer> entry : conteoPaises.entrySet()) {
            dataset.setValue(entry.getKey(), entry.getValue());
        }

        // 2. Crear el gráfico de JFreeChart
        JFreeChart chart = ChartFactory.createPieChart(
            "Distribución de Usuarios por País", // Título
            dataset,                             // Datos
            true,                                // Incluir leyenda
            true,                                // Tooltips (al pasar el mouse)
            false                                // URLs
        );

        // 3. Crear el panel especial de la librería para mostrar el gráfico
        ChartPanel panelGrafico = new ChartPanel(chart);
        panelGrafico.setMouseWheelEnabled(true); // Permite hacer zoom con el scroll
        
        add(panelGrafico, BorderLayout.CENTER);
        
        // Botón para cerrar
        JButton btnCerrar = new JButton("Cerrar Reporte");
        Estilizador.aplicarEstiloBoton(btnCerrar);
        btnCerrar.addActionListener(e -> dispose());
        add(btnCerrar, BorderLayout.SOUTH);
    }
}