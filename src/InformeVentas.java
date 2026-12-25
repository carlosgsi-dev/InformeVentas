import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.regex.Pattern;

public class InformeVentas extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField txtFiltro;
    private JButton btnCalcular;
    private JLabel lblTotal;

    public InformeVentas() {
        // Configuración de la ventana principal (JFrame)
        setTitle("Informe de pedidos");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel superior con el título y el campo de filtro
        JPanel panelSuperior = new JPanel(new BorderLayout(5, 5));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        JLabel lblTitulo = new JLabel("Informe de pedidos de productos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelSuperior.add(lblTitulo, BorderLayout.NORTH);

        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltro.add(new JLabel("Filtrar producto:"));
        txtFiltro = new JTextField(20);
        panelFiltro.add(txtFiltro);
        panelSuperior.add(panelFiltro, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.NORTH);

        // Modelo de datos con Nombre, Precio, Cantidad y Total por producto
        String[] columnas = {"Nombre del producto", "Precio (€)", "Cantidad", "Total (€)"};
        Object[][] datos = {
                {"Teclado mecánico", 49.99, 2, "0,00 €"},
                {"Ratón inalámbrico", 24.50, 3, "0,00 €"},
                {"Monitor 24 pulgadas", 159.00, 1, "0,00 €"},
                {"Auriculares USB", 35.90, 2, "0,00 €"},
                {"Alfombrilla XL", 14.95, 4, "0,00 €"}
        };

        modelo = new DefaultTableModel(datos, columnas);
        tabla = new JTable(modelo);
        tabla.setRowHeight(25);

        // Sorter para aplicar el filtro sobre la tabla
        sorter = new TableRowSorter<>(modelo);
        tabla.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        add(scrollPane, BorderLayout.CENTER);

        // Panel inferior con el botón de cálculo y el resultado general
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        btnCalcular = new JButton("Calcular totales");
        lblTotal = new JLabel("Total general: 0,00 €");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 15));

        panelInferior.add(btnCalcular);
        panelInferior.add(lblTotal);
        add(panelInferior, BorderLayout.SOUTH);

        // Evento del botón para calcular totales
        btnCalcular.addActionListener(e -> calcularTotales());

        // Evento de teclado para filtrar en tiempo real al escribir
        txtFiltro.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filtrarTabla();
            }
        });
    }

    // Calcula precio x cantidad de cada producto y el total general de las filas visibles
    private void calcularTotales() {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            double precio = Double.parseDouble(modelo.getValueAt(i, 1).toString());
            int cantidad = Integer.parseInt(modelo.getValueAt(i, 2).toString());
            double subtotal = precio * cantidad;
            modelo.setValueAt(String.format("%.2f €", subtotal), i, 3);
        }

        double totalGeneral = 0.0;
        for (int i = 0; i < tabla.getRowCount(); i++) {
            int filaModelo = tabla.convertRowIndexToModel(i);
            double precio = Double.parseDouble(modelo.getValueAt(filaModelo, 1).toString());
            int cantidad = Integer.parseInt(modelo.getValueAt(filaModelo, 2).toString());
            totalGeneral += precio * cantidad;
        }
        lblTotal.setText(String.format("Total general: %.2f €", totalGeneral));
    }

    // Filtra la columna 0 (Nombre del producto) ignorando mayúsculas y minúsculas
    private void filtrarTabla() {
        String texto = txtFiltro.getText().trim();
        if (texto.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(texto), 0));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InformeVentas().setVisible(true);
        });
    }
}