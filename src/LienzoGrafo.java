import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class LienzoGrafo extends JPanel {
    private ArrayList<Nodo> nodos;
    private ArrayList<Arista> aristas;
    private int[] coloresNodos;

    private Color[] paleta = {
            Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW,
            Color.CYAN, Color.MAGENTA, Color.PINK, Color.LIGHT_GRAY
    };

    public LienzoGrafo(ArrayList<Nodo> nodos, ArrayList<Arista> aristas, int[] coloresNodos) {
        this.nodos = nodos;
        this.aristas = aristas;
        this.coloresNodos = coloresNodos;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Dibujar aristas primero (quedan por detrás de los nodos)
        for (Arista a : aristas) {
            a.pintar(g2d);
        }

        // 2. Dibujar nodos encima
        for (int i = 0; i < nodos.size(); i++) {
            Nodo n = nodos.get(i);
            int indiceColor = coloresNodos[i] % paleta.length;
            n.pintar(g2d, paleta[indiceColor]);
        }
    }
}
