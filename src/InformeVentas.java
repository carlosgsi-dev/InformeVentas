import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InformeVentas extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnCalcular;
    private JLabel lblTotal;

    public InformeVentas() {
        // Configuración de la ventana principal (JFrame)
        setTitle("Informe de ventas");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana en pantalla
        setLayout(new BorderLayout(10, 10));

        // Título descriptivo en la parte superior
        JLabel lblTitulo = new JLabel("Informe de ventas de productos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // Modelo de datos (DefaultTableModel) con 2 columnas y 5 registros simulados
        String[] columnas = {"Nombre del producto", "Precio (€)"};
        Object[][] datos = {
                {"Teclado mecánico", 49.99},
                {"Ratón inalámbrico", 24.50},
                {"Monitor 24 pulgadas", 159.00},
                {"Auriculares USB", 35.90},
                {"Alfombrilla XL", 14.95}
        };

        modelo = new DefaultTableModel(datos, columnas);
        tabla = new JTable(modelo);
        tabla.setRowHeight(25);

        // JTable dentro de un JScrollPane
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        add(scrollPane, BorderLayout.CENTER);

        // Panel inferior con el botón y el JLabel del resultado
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        btnCalcular = new JButton("Calcular total");
        lblTotal = new JLabel("Total: 0,00 €");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 15));

        panelInferior.add(btnCalcular);
        panelInferior.add(lblTotal);
        add(panelInferior, BorderLayout.SOUTH);

        // Acción al pulsar el botón
        btnCalcular.addActionListener(e -> calcularTotal());
    }

    // Recorre la columna de precios, los suma y actualiza el JLabel
    private void calcularTotal() {
        double total = 0.0;
        for (int i = 0; i < modelo.getRowCount(); i++) {
            double precio = Double.parseDouble(modelo.getValueAt(i, 1).toString());
            total += precio;
        }
        lblTotal.setText(String.format("Total: %.2f €", total));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InformeVentas().setVisible(true);
        });
    }
}