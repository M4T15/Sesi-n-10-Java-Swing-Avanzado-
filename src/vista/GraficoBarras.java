package vista;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import modelo.Producto;

//Configuracion de los graficos de barras
public class GraficoBarras extends JPanel {
    private List<Producto> productos = new ArrayList<>();

    public GraficoBarras() {
        setPreferredSize(new Dimension(700, 220));
        setBackground(Color.WHITE);
    }

    public void setDatos(List<Producto> productos) {
        this.productos = productos;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int mIzq = 50, mInf = 40, mSup = 30;
        int alto = getHeight() - mInf - mSup;
        int ancho = getWidth() - mIzq - 20;

        g2.setColor(Color.BLACK);
        g2.drawString("Stock por producto", mIzq, 18);
        g2.drawLine(mIzq, mSup, mIzq, mSup + alto);
        g2.drawLine(mIzq, mSup + alto, mIzq + ancho, mSup + alto);

        if (productos.isEmpty()) return;

        int max = 1;
        for (Producto p : productos) max = Math.max(max, p.getStock());

        int n = productos.size();
        int paso = ancho / n;
        int anchoBarra = Math.max(10, paso - 14);

        for (int i = 0; i < n; i++) {
            Producto p = productos.get(i);
            int h = (int) ((double) p.getStock() / max * (alto - 10));
            int x = mIzq + i * paso + 7;
            int y = mSup + alto - h;

            g2.setColor(p.getStock() <= 10 ? new Color(210, 80, 80) : new Color(100, 150, 200));
            g2.fillRect(x, y, anchoBarra, h);

            g2.setColor(Color.BLACK);
            g2.drawString(String.valueOf(p.getStock()), x + 2, y - 4);
            String nombre = p.getNombre().length() > 9 ? p.getNombre().substring(0, 9) + "." : p.getNombre();
            g2.drawString(nombre, x - 2, mSup + alto + 15);
        }
    }
}
