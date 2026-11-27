import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

/**
 * Panel donde se dibuja el gráfico de líneas con las temperaturas de la semana.
 */
public class GraficoPanel extends JPanel {

    private static final String[] DIAS = {
        "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    };

    private static final int MARGEN_IZQ = 60;
    private static final int MARGEN_DER = 30;
    private static final int MARGEN_SUP = 35;
    private static final int MARGEN_INF = 50;

    private double[] temperaturas; // null mientras no se haya graficado nada

    public GraficoPanel() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createTitledBorder("Gráfico de temperaturas"));
    }

    /** Actualiza los datos y vuelve a dibujar el gráfico. */
    public void setTemperaturas(double[] temperaturas) {
        this.temperaturas = temperaturas;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        if (temperaturas == null) {
            g2.setColor(Color.GRAY);
            g2.setFont(getFont().deriveFont(Font.ITALIC, 14f));
            String msg = "Ingrese las temperaturas y presione \"Mostrar Gráfico\"";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(msg, (getWidth() - fm.stringWidth(msg)) / 2, getHeight() / 2);
            g2.dispose();
            return;
        }

        int ancho = getWidth() - MARGEN_IZQ - MARGEN_DER;
        int alto = getHeight() - MARGEN_SUP - MARGEN_INF;
        if (ancho <= 0 || alto <= 0) {
            g2.dispose();
            return;
        }

        // Rango del eje Y (múltiplos de 5, con un poco de holgura)
        double min = temperaturas[0];
        double max = temperaturas[0];
        for (double t : temperaturas) {
            min = Math.min(min, t);
            max = Math.max(max, t);
        }
        double minY = Math.floor((min - 1) / 5.0) * 5;
        double maxY = Math.ceil((max + 1) / 5.0) * 5;

        g2.setFont(getFont().deriveFont(12f));
        FontMetrics fm = g2.getFontMetrics();

        // Cuadrícula horizontal y etiquetas del eje Y
        for (double v = minY; v <= maxY; v += 5) {
            int y = yPixel(v, minY, maxY, alto);
            g2.setColor(new Color(225, 225, 225));
            g2.drawLine(MARGEN_IZQ, y, MARGEN_IZQ + ancho, y);
            g2.setColor(Color.DARK_GRAY);
            String etiqueta = (int) v + "°";
            g2.drawString(etiqueta, MARGEN_IZQ - 8 - fm.stringWidth(etiqueta), y + fm.getAscent() / 2 - 1);
        }

        // Etiquetas del eje X (días) y marcas verticales
        for (int i = 0; i < 7; i++) {
            int x = xPixel(i, ancho);
            g2.setColor(new Color(240, 240, 240));
            g2.drawLine(x, MARGEN_SUP, x, MARGEN_SUP + alto);
            g2.setColor(Color.DARK_GRAY);
            g2.drawString(DIAS[i], x - fm.stringWidth(DIAS[i]) / 2, MARGEN_SUP + alto + 20);
        }

        // Ejes
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2f));
        g2.drawLine(MARGEN_IZQ, MARGEN_SUP, MARGEN_IZQ, MARGEN_SUP + alto);
        g2.drawLine(MARGEN_IZQ, MARGEN_SUP + alto, MARGEN_IZQ + ancho, MARGEN_SUP + alto);

        // Línea que conecta los puntos
        Path2D.Double linea = new Path2D.Double();
        for (int i = 0; i < 7; i++) {
            int x = xPixel(i, ancho);
            int y = yPixel(temperaturas[i], minY, maxY, alto);
            if (i == 0) {
                linea.moveTo(x, y);
            } else {
                linea.lineTo(x, y);
            }
        }
        g2.setColor(new Color(30, 110, 200));
        g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(linea);

        // Puntos y valor de cada día
        for (int i = 0; i < 7; i++) {
            int x = xPixel(i, ancho);
            int y = yPixel(temperaturas[i], minY, maxY, alto);

            g2.setColor(new Color(220, 50, 50));
            g2.fillOval(x - 5, y - 5, 10, 10);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawOval(x - 5, y - 5, 10, 10);

            g2.setColor(Color.BLACK);
            String valor = String.format("%.1f°", temperaturas[i]);
            g2.drawString(valor, x - fm.stringWidth(valor) / 2, y - 10);
        }

        g2.dispose();
    }

    private int xPixel(int indice, int ancho) {
        return MARGEN_IZQ + (int) Math.round(indice * ancho / 6.0);
    }

    private int yPixel(double valor, double minY, double maxY, int alto) {
        return MARGEN_SUP + (int) Math.round((maxY - valor) / (maxY - minY) * alto);
    }
}
