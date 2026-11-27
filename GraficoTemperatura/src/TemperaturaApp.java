import javax.swing.*;
import java.awt.*;

/**
 * Aplicación para registrar la temperatura diaria de una semana
 * y visualizarla en un gráfico de líneas.
 */
public class TemperaturaApp extends JFrame {

    private static final String[] DIAS = {
        "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    };

    private final JTextField[] campos = new JTextField[7];
    private final JButton btnMostrar = new JButton("Mostrar Gráfico");
    private final GraficoPanel grafico = new GraficoPanel();

    public TemperaturaApp() {
        super("Temperatura semanal");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(construirPanelEntrada(), BorderLayout.NORTH);
        add(grafico, BorderLayout.CENTER);

        btnMostrar.addActionListener(e -> mostrarGrafico());

        setSize(850, 560);
        setMinimumSize(new Dimension(700, 450));
        setLocationRelativeTo(null);
    }

    private JPanel construirPanelEntrada() {
        JPanel entrada = new JPanel(new BorderLayout(5, 10));
        entrada.setBorder(BorderFactory.createEmptyBorder(10, 15, 0, 15));

        // Dos filas: etiquetas con el nombre del día y campos de texto
        JPanel cuadricula = new JPanel(new GridLayout(2, 7, 8, 4));
        for (String dia : DIAS) {
            cuadricula.add(new JLabel(dia, SwingConstants.CENTER));
        }
        for (int i = 0; i < 7; i++) {
            campos[i] = new JTextField(5);
            campos[i].setHorizontalAlignment(SwingConstants.CENTER);
            cuadricula.add(campos[i]);
        }

        JPanel boton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        boton.add(btnMostrar);

        entrada.add(new JLabel("Temperatura de cada día (°C):"), BorderLayout.NORTH);
        entrada.add(cuadricula, BorderLayout.CENTER);
        entrada.add(boton, BorderLayout.SOUTH);
        return entrada;
    }

    /** Valida los 7 campos y actualiza el gráfico. */
    private void mostrarGrafico() {
        double[] temperaturas = new double[7];

        for (int i = 0; i < 7; i++) {
            String texto = campos[i].getText().trim().replace(',', '.');
            if (texto.isEmpty()) {
                error("Falta ingresar la temperatura del " + DIAS[i].toLowerCase() + ".", campos[i]);
                return;
            }
            try {
                temperaturas[i] = Double.parseDouble(texto);
            } catch (NumberFormatException ex) {
                error("La temperatura del " + DIAS[i].toLowerCase()
                        + " no es un número válido (ej: 22.5).", campos[i]);
                return;
            }
        }

        grafico.setTemperaturas(temperaturas);
    }

    private void error(String mensaje, JTextField campo) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato inválido", JOptionPane.ERROR_MESSAGE);
        campo.requestFocusInWindow();
        campo.selectAll();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TemperaturaApp().setVisible(true));
    }
}
