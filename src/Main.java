import controlador.ProductoController;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import modelo.ProductoDAO;
import vista.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
            VentanaPrincipal vista = new VentanaPrincipal();
            new ProductoController(vista, new ProductoDAO());
            vista.setVisible(true);
        });
    }
}
