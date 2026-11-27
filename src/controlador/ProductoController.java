package controlador;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Producto;
import modelo.ProductoDAO;
import util.Sonido;
import vista.VentanaPrincipal;

public class ProductoController {
    private final VentanaPrincipal vista;
    private final ProductoDAO dao;
    private List<Producto> productos = new ArrayList<>();

    public ProductoController(VentanaPrincipal vista, ProductoDAO dao) {
        this.vista = vista;
        this.dao = dao;

        vista.btnAgregar.addActionListener(e -> agregar());
        vista.btnActualizar.addActionListener(e -> actualizar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiarFormulario());
        vista.btnVender.addActionListener(e -> vender());

     // Cuando el usuario hace clic en una fila, mostrar sus datos en el formulario
        vista.getTabla().getSelectionModel().addListSelectionListener(e -> {
            int fila = vista.getTabla().getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0 && fila < productos.size()) {
                vista.mostrarProducto(productos.get(fila));
            }
        });

        cargar();
    }

    private void cargar() {
        try {
            productos = dao.listar();
            vista.mostrarProductos(productos);
        } catch (SQLException ex) {
            vista.error("No se pudo leer la base de datos:\n" + ex.getMessage());
        }
    }

    /** Toma lo que escribió el usuario en el formulario, lo revisa y crea un Producto. */
    private Producto leerFormulario() {
        String nombre = vista.getNombre();
        if (nombre.isEmpty()) { vista.error("El nombre es obligatorio."); return null; }
        try {
            double precio = Double.parseDouble(vista.getPrecioTexto());
            int stock = Integer.parseInt(vista.getStockTexto());
            if (precio < 0 || stock < 0) { vista.error("Precio y stock no pueden ser negativos."); return null; }
            return new Producto(nombre, precio, stock, vista.getCategoria());
        } catch (NumberFormatException ex) {
            vista.error("Ingrese un precio (ej. 3.50) y un stock (entero) válidos.");
            return null;
        }
    }

    private Producto seleccionado() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila < 0) { vista.error("Seleccione un producto de la tabla."); return null; }
        return productos.get(fila);
    }

    private void agregar() {
        Producto p = leerFormulario();
        if (p == null) return;
        try {
            dao.insertar(p);
            cargar();
            vista.limpiarFormulario();
        } catch (SQLException ex) { vista.error(ex.getMessage()); }
    }

    private void actualizar() {
        Producto sel = seleccionado();
        Producto datos = (sel == null) ? null : leerFormulario();
        if (datos == null) return;
        sel.setNombre(datos.getNombre());
        sel.setPrecio(datos.getPrecio());
        sel.setStock(datos.getStock());
        sel.setCategoria(datos.getCategoria());
        try {
            dao.actualizar(sel);
            cargar();
        } catch (SQLException ex) { vista.error(ex.getMessage()); }
    }

    private void eliminar() {
        Producto sel = seleccionado();
        if (sel == null) return;
        try {
            dao.eliminar(sel.getId());
            cargar();
            vista.limpiarFormulario();
        } catch (SQLException ex) { vista.error(ex.getMessage()); }
    }

    private void vender() {
        Producto sel = seleccionado();
        if (sel == null) return;
        int cantidad = vista.getCantidadVenta();
        try {
            if (dao.vender(sel.getId(), cantidad)) {
                Sonido.reproducir("sonidos/venta.wav");
                vista.mensaje(String.format("Venta registrada: %d x %s = S/ %.2f",
                        cantidad, sel.getNombre(), cantidad * sel.getPrecio()));
                cargar();
            } else {
                Sonido.reproducir("sonidos/error.wav");
                vista.error("Stock insuficiente.");
            }
        } catch (SQLException ex) { vista.error(ex.getMessage()); }
    }
}
