import java.awt.*;

public class Nodo {
    private int id;
    private String nombre;
    private float x, y;
    public static final int diametro = 40;

    public Nodo(int id, String nombre, float x, float y) {
        this.id = id;
        this.nombre = nombre;
        this.x = x;
        this.y = y;
    }

    public int getId() { return id; }
    public float getX() { return x; }
    public float getY() { return y; }
    public String getNombre() { return nombre; }

    public void pintar(Graphics g, Color colorNodo) {
        g.setColor(colorNodo);
        g.fillOval((int) x - diametro / 2, (int) y - diametro / 2, diametro, diametro);
        g.setColor(Color.BLACK);
        g.drawOval((int) x - diametro / 2, (int) y - diametro / 2, diametro, diametro);

        FontMetrics fm = g.getFontMetrics();
        int width = fm.stringWidth(nombre);
        int height = fm.getHeight();
        int ascent = fm.getAscent();
        g.drawString(nombre, (int) x - width / 2, (int) y + (ascent - height / 2));
    }
}
