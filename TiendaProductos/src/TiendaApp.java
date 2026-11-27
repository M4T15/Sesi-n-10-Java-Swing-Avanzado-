import javax.swing.*;
import java.awt.*;

/**
 * Interfaz Swing para gestionar la información de un producto.
 */
public class TiendaApp extends JFrame {

    // Modelo de datos
    private final Producto producto = new Producto();

    // Componentes de la interfaz
    private final JTextField txtNombre = new JTextField(20);
    private final JTextField txtPrecio = new JTextField(20);
    private final JTextField txtStock = new JTextField(20);
    private final JTextField txtCategoria = new JTextField(20);
    private final JButton btnActualizar = new JButton("Actualizar Producto");
    private final JLabel lblInfo = new JLabel("Aún no se ha ingresado ningún producto.");

    public TiendaApp() {
        super("Gestión de Producto - Tienda");
        configurarVentana();
        construirInterfaz();
        btnActualizar.addActionListener(e -> actualizarProducto());
    }

    private void configurarVentana() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
    }

    private void construirInterfaz() {
        // Panel del formulario
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        agregarFila(form, gbc, 0, "Nombre:", txtNombre);
        agregarFila(form, gbc, 1, "Precio:", txtPrecio);
        agregarFila(form, gbc, 2, "Cantidad en stock:", txtStock);
        agregarFila(form, gbc, 3, "Categoría:", txtCategoria);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        form.add(btnActualizar, gbc);

        // Panel de resultado
        JPanel resultado = new JPanel(new BorderLayout());
        resultado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 15, 15),
                BorderFactory.createTitledBorder("Información del producto")));
        lblInfo.setVerticalAlignment(SwingConstants.TOP);
        lblInfo.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        resultado.add(lblInfo, BorderLayout.CENTER);

        add(form, BorderLayout.NORTH);
        add(resultado, BorderLayout.CENTER);

        setSize(430, 420);
        setLocationRelativeTo(null);
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc, int fila,
                             String texto, JTextField campo) {
        gbc.gridwidth = 1;
        gbc.gridy = fila;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel(texto), gbc);
        gbc.gridx = 1;
        panel.add(campo, gbc);
    }

    /**
     * Valida los campos, actualiza el modelo y refresca la etiqueta.
     */
    private void actualizarProducto() {
        String nombre = txtNombre.getText().trim();
        String categoria = txtCategoria.getText().trim();

        if (nombre.isEmpty() || categoria.isEmpty()) {
            mostrarError("El nombre y la categoría no pueden estar vacíos.");
            return;
        }

        double precio;
        int stock;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim().replace(',', '.'));
            if (precio < 0) {
                mostrarError("El precio no puede ser negativo.");
                return;
            }
        } catch (NumberFormatException ex) {
            mostrarError("El precio debe ser un número válido (ej: 25.50).");
            return;
        }

        try {
            stock = Integer.parseInt(txtStock.getText().trim());
            if (stock < 0) {
                mostrarError("La cantidad en stock no puede ser negativa.");
                return;
            }
        } catch (NumberFormatException ex) {
            mostrarError("La cantidad en stock debe ser un número entero.");
            return;
        }

        // Actualizar el modelo de datos
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setCantidadStock(stock);
        producto.setCategoria(categoria);

        // Mostrar la información del modelo en la etiqueta
        lblInfo.setText(String.format(
                "<html><b>Nombre:</b> %s<br>" +
                "<b>Precio:</b> $%.2f<br>" +
                "<b>Stock:</b> %d unidades<br>" +
                "<b>Categoría:</b> %s</html>",
                escapar(producto.getNombre()),
                producto.getPrecio(),
                producto.getCantidadStock(),
                escapar(producto.getCategoria())));
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato inválido", JOptionPane.ERROR_MESSAGE);
    }

    // Evita que texto con símbolos < > & rompa el HTML de la etiqueta
    private String escapar(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TiendaApp().setVisible(true));
    }
}
