import java.util.Arrays;
import java.util.LinkedList;

public class GrafoColor {
    private int nNodos;
    private LinkedList<Integer>[] adyacencia;
    public GrafoColor(int n) {
        nNodos = n;
        adyacencia = new LinkedList[n];
        for (int i = 0; i < n; ++i) adyacencia[i] = new LinkedList<>();
    }
    public void agregarArista(int v, int w) {//Creamos una arista dandole los dos nodos que conecta
        adyacencia[v].add(w); adyacencia[w].add(v);
    }
    public void colorear() {
        int[] resultado = new int[nNodos];
        Arrays.fill(resultado, -1);
        resultado[0] = 0; // Primer nodo toma color 0
        boolean[] disponible = new boolean[nNodos];
        for (int u = 1; u < nNodos; u++) {
// Marcar colores de vecinos como no disponibles
            for (int vecino : adyacencia[u]) {
                if (resultado[vecino] != -1) {
                    disponible[resultado[vecino]] = true;
                }
            }
// Buscar primer color libre
            int cr;
            for (cr = 0; cr < nNodos; cr++) {
                if (!disponible[cr]) break;
            }
            resultado[u] = cr; // Asignación
            Arrays.fill(disponible, false); // Reset operativo
        }
// Presentación de resultados en consola
        for (int u = 0; u <  nNodos; u++) {
            System.out.println("Vértice " + u + " -> Color " + resultado[u]);
        }
    }
    public static void main(String[] args) {
        GrafoColor g = new GrafoColor(5);

        // Agregamos las aristas del grafo
        g.agregarArista(0, 1);
        g.agregarArista(0, 2);
        g.agregarArista(1, 2);
        g.agregarArista(1, 3);
        g.agregarArista(2, 3);
        g.agregarArista(3, 4);

        System.out.println("Asignación de colores del grafo:");
        // Ejecutamos el algoritmo
        g.colorear();
    }
}

