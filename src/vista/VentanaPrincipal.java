package vista;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Producto;

public class VentanaPrincipal extends JFrame {
    private final JTextField txtNombre = new JTextField(14);
    private final JTextField txtPrecio = new JTextField(6);
    private final JTextField txtStock = new JTextField(6);
    private final JComboBox<String> cmbCategoria = new JComboBox<>(
            new String[]{"Lápices", "Colores", "Tijeras", "Cuadernos", "Papelería", "Otros"});
    private final JSpinner spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));

    public final JButton btnAgregar = new JButton("Agregar");
    public final JButton btnActualizar = new JButton("Actualizar");
    public final JButton btnEliminar = new JButton("Eliminar");
    public final JButton btnLimpiar = new JButton("Limpiar");
    public final JButton btnVender = new JButton("Vender");

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Precio (S/)", "Stock", "Categoría"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable tabla = new JTable(modeloTabla);
    private final GraficoBarras grafico = new GraficoBarras();

    public VentanaPrincipal() {
        super("Libralink Gestor");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Nombre:"));    form.add(txtNombre);
        form.add(new JLabel("Precio:"));    form.add(txtPrecio);
        form.add(new JLabel("Stock:"));     form.add(txtStock);
        form.add(new JLabel("Categoría:")); form.add(cmbCategoria);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botones.add(btnAgregar); botones.add(btnActualizar);
        botones.add(btnEliminar); botones.add(btnLimpiar);
        botones.add(new JLabel("   Cantidad a vender:"));
        botones.add(spnCantidad); botones.add(btnVender);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(form, BorderLayout.NORTH);
        norte.add(botones, BorderLayout.SOUTH);
        add(norte, BorderLayout.NORTH);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(tabla), grafico);
        split.setResizeWeight(0.55);
        add(split, BorderLayout.CENTER);
    }

    // ---- Lectura de campos ----
    public String getNombre() { return txtNombre.getText().trim(); }
    public String getPrecioTexto() { return txtPrecio.getText().trim(); }
    public String getStockTexto() { return txtStock.getText().trim(); }
    public String getCategoria() { return (String) cmbCategoria.getSelectedItem(); }
    public int getCantidadVenta() { return (Integer) spnCantidad.getValue(); }
    public JTable getTabla() { return tabla; }

    // ---- Escritura en la vista ----
    public void mostrarProducto(Producto p) {
        txtNombre.setText(p.getNombre());
        txtPrecio.setText(String.valueOf(p.getPrecio()));
        txtStock.setText(String.valueOf(p.getStock()));
        cmbCategoria.setSelectedItem(p.getCategoria());
    }

    public void limpiarFormulario() {
        txtNombre.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        cmbCategoria.setSelectedIndex(0);
        spnCantidad.setValue(1);
        tabla.clearSelection();
    }

    public void mostrarProductos(List<Producto> lista) {
        modeloTabla.setRowCount(0);
        for (Producto p : lista) {
            modeloTabla.addRow(new Object[]{p.getId(), p.getNombre(), p.getPrecio(), p.getStock(), p.getCategoria()});
        }
        grafico.setDatos(lista);
    }

    public void mensaje(String texto) { JOptionPane.showMessageDialog(this, texto); }
    public void error(String texto) { JOptionPane.showMessageDialog(this, texto, "Error", JOptionPane.ERROR_MESSAGE); }
}
