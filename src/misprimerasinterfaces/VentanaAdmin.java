package misprimerasinterfaces;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class VentanaAdmin extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private ArrayList<Usuario> lista;
    private JTable tabla;
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> sorter;

    // Componentes del Dashboard
    private JLabel lblTotal, lblPaisTop, lblReloj;
    private JProgressBar barHombres, barMujeres;

    public VentanaAdmin(ArrayList<Usuario> lista) {
        this.lista = lista;
        setTitle("Panel de Control - Administrador Pro");
        setSize(1150, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- 1. DASHBOARD DE TARJETAS ---
        lblTotal = new JLabel("0");
        lblPaisTop = new JLabel("-");
        lblReloj = new JLabel("--/--/-- --:--:--", SwingConstants.RIGHT);
        lblReloj.setFont(new Font("Monospaced", Font.BOLD, 14));
        lblReloj.setForeground(new Color(127, 140, 141));

        barHombres = new JProgressBar(0, 100);
        barHombres.setStringPainted(true);
        barHombres.setForeground(new Color(41, 128, 185));
        barHombres.setBackground(Color.WHITE);

        barMujeres = new JProgressBar(0, 100);
        barMujeres.setStringPainted(true);
        barMujeres.setForeground(new Color(142, 68, 173));
        barMujeres.setBackground(Color.WHITE);

        JPanel panelDashboard = new JPanel(new GridLayout(1, 3, 20, 0));
        panelDashboard.setBackground(new Color(245, 247, 250));
        panelDashboard.setBorder(new EmptyBorder(15, 20, 15, 20));

        panelDashboard.add(crearTarjeta("Total Usuarios", lblTotal, new Color(52, 152, 219)));
        panelDashboard.add(crearTarjeta("País Predominante", lblPaisTop, new Color(46, 204, 113)));
        
        JPanel cardGenero = new JPanel(new GridLayout(2, 1, 5, 5));
        cardGenero.setBackground(Color.WHITE);
        cardGenero.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        cardGenero.add(new JLabel("Distribución Género:"));
        JPanel pBarra = new JPanel(new GridLayout(1, 2, 5, 0));
        pBarra.setOpaque(false);
        pBarra.add(barHombres); pBarra.add(barMujeres);
        cardGenero.add(pBarra);
        panelDashboard.add(cardGenero);

        // --- 2. BARRA DE HERRAMIENTAS ---
        JPanel panelHerramientas = new JPanel(new BorderLayout());
        panelHerramientas.setBackground(Estilizador.GRIS_FONDO);
        panelHerramientas.setBorder(new EmptyBorder(10, 20, 10, 20));

        JTextField txtBuscador = new JTextField(15);
        Estilizador.aplicarEstiloCampo(txtBuscador);
        JPanel pBusq = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pBusq.setOpaque(false);
        pBusq.add(new JLabel("🔍 Buscar:"));
        pBusq.add(txtBuscador);

        JPanel pAcciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        pAcciones.setOpaque(false);

        JButton btnReportePro = new JButton("📊 Gráficos");
        Estilizador.aplicarEstiloBoton(btnReportePro);
        btnReportePro.setBackground(new Color(155, 89, 182));

        JButton btnPDF = new JButton("📄 Generar PDF");
        Estilizador.aplicarEstiloBoton(btnPDF);
        btnPDF.setBackground(new Color(231, 76, 60)); // Color rojo PDF

        JButton btnExportar = new JButton("Exportar CSV");
        Estilizador.aplicarEstiloBoton(btnExportar);
        btnExportar.setBackground(new Color(39, 174, 96));

        pAcciones.add(btnReportePro);
        pAcciones.add(btnPDF);
        pAcciones.add(btnExportar);
        panelHerramientas.add(pBusq, BorderLayout.WEST);
        panelHerramientas.add(pAcciones, BorderLayout.EAST);

        // --- 3. TABLA ---
        String[] columnas = {"Nombre", "Email", "Teléfono", "Género", "País", "Intereses"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla = new JTable(modelo);
        sorter = new TableRowSorter<>(modelo);
        tabla.setRowSorter(sorter);
        actualizarTabla();

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                ReproductorSonidos.tocar("Select.wav");
            }
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int seleccion = tabla.getSelectedRow();
                    int filaReal = tabla.convertRowIndexToModel(seleccion);
                    VentanaUsuario v = new VentanaUsuario(lista, lista.get(filaReal));
                    v.setVisible(true);
                    v.addWindowListener(new WindowAdapter() {
                        public void windowClosed(WindowEvent ev) { actualizarTabla(); }
                    });
                }
            }
        });

        // --- LÓGICA DE ACCIONES ---
        btnReportePro.addActionListener(e -> {
            new VentanaReportes(lista).setVisible(true);
        });

        btnPDF.addActionListener(e -> {
            GeneradorPDF.generarReporte(lista, "Reporte_Usuarios.pdf");
            Toast.exito(this, "PDF generado con éxito");
        });

        btnExportar.addActionListener(e -> {
            try (PrintWriter pw = new PrintWriter(new File("reporte_usuarios.csv"))) {
                pw.println("Nombre;Email;Telefono;Genero;Pais;Intereses");
                for (Usuario u : lista) {
                    pw.println(u.getNombre()+";"+u.getEmail()+";"+u.getTelefono()+";"+u.getGenero()+";"+u.getPais()+";"+u.getIntereses());
                }
                Toast.exito(this, "Reporte CSV guardado");
            } catch (Exception ex) { 
                Toast.error(this, "Error al exportar");
                ex.printStackTrace(); 
            }
        });

        txtBuscador.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + txtBuscador.getText()));
            }
        });

        // --- MONTAJE ---
        JPanel norte = new JPanel(new BorderLayout());
        JPanel pRelojContenedor = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pRelojContenedor.setBackground(new Color(245, 247, 250));
        pRelojContenedor.add(lblReloj);
        
        norte.add(pRelojContenedor, BorderLayout.NORTH);
        norte.add(panelDashboard, BorderLayout.CENTER);
        norte.add(panelHerramientas, BorderLayout.SOUTH);

        add(norte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnEliminar = new JButton("Eliminar Registro");
        Estilizador.aplicarEstiloBoton(btnEliminar);
        btnEliminar.setBackground(new Color(192, 57, 43));
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                int resp = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (resp == JOptionPane.YES_OPTION) {
                    lista.remove(tabla.convertRowIndexToModel(fila));
                    GestorDatos.guardarUsuarios(lista);
                    actualizarTabla();
                    Toast.error(this, "Registro eliminado");
                }
            } else {
                Toast.error(this, "Selecciona una fila primero");
            }
        });

        JPanel sur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sur.add(new JLabel("💡 Doble clic para editar datos "));
        sur.add(btnEliminar);
        add(sur, BorderLayout.SOUTH);

        iniciarReloj();
    }

    private JPanel crearTarjeta(String titulo, JLabel valor, Color colorBorde) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        JLabel lblT = new JLabel(titulo);
        lblT.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblT.setForeground(Color.GRAY);
        valor.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valor.setForeground(new Color(44, 62, 80));
        JPanel barraColor = new JPanel();
        barraColor.setBackground(colorBorde);
        barraColor.setPreferredSize(new Dimension(5, 0));
        p.add(lblT, BorderLayout.NORTH);
        p.add(valor, BorderLayout.CENTER);
        p.add(barraColor, BorderLayout.WEST);
        return p;
    }

    private void iniciarReloj() {
        Timer timer = new Timer(1000, e -> {
            lblReloj.setText(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()));
        });
        timer.start();
    }

    public void actualizarTabla() {
        modelo.setRowCount(0);
        int h = 0, m = 0;
        Map<String, Integer> paises = new HashMap<>();
        for (Usuario u : lista) {
            modelo.addRow(new Object[]{u.getNombre(), u.getEmail(), u.getTelefono(), u.getGenero(), u.getPais(), u.getIntereses()});
            if (u.getGenero().startsWith("Masc")) h++;
            else if (u.getGenero().startsWith("Fem")) m++;
            paises.put(u.getPais(), paises.getOrDefault(u.getPais(), 0) + 1);
        }
        lblTotal.setText(String.valueOf(lista.size()));
        String top = paises.isEmpty() ? "-" : paises.entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse("-");
        lblPaisTop.setText(top);
        if (!lista.isEmpty()) {
            int porcH = (h * 100) / lista.size();
            int porcM = (m * 100) / lista.size();
            barHombres.setValue(porcH); barHombres.setString(porcH + "% ♂️");
            barMujeres.setValue(porcM); barMujeres.setString(porcM + "% ♀️");
        } else {
            barHombres.setValue(0); barMujeres.setValue(0);
            barHombres.setString("0%"); barMujeres.setString("0%");
        }
    }
}