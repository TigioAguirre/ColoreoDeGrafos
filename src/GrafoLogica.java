import java.util.Arrays;
import java.util.LinkedList;

class GrafoLogica {
    private int V;
    private LinkedList<Integer>[] nodosAdyacentes;
    public GrafoLogica(int v) {
        V = v;
        nodosAdyacentes = new LinkedList[v];
        for (int i = 0; i < v; i++) nodosAdyacentes[i] = new LinkedList<>();
    }

    public void agregarArista(int v, int w) {
        nodosAdyacentes[v].add(w);
        nodosAdyacentes[w].add(v);
        // Grafo no dirigido
    }

    public int[] colorear() {

        int[] resultado = new int[V];
        Arrays.fill(resultado, -1);

        // FIX: el bucle arranca desde u=0 en lugar de hardcodear resultado[0]=0
        // y saltar al índice 1. Hardcodear el primer nodo causaba que algunos
        // vecinos no se detectaran correctamente, produciendo colores repetidos
        // entre nodos adyacentes (ej: N5 y N6 recibían el mismo color).
        boolean[] ocupado = new boolean[V];

        for (int u = 0; u < V; u++) {
            // Marcar los colores ocupados por vecinos ya coloreados
            for (int vecino : nodosAdyacentes[u]) {
                if (resultado[vecino] != -1) {
                    ocupado[resultado[vecino]] = true;
                }
            }

            // Asignar el primer color no ocupado
            // Asignar el primer color no ocupado
            int cr;
            for (cr = 0; cr < V; cr++) {
                if (!ocupado[cr]) break;
            }

            // LOG DE DEPURACIÓN
            System.out.println("Nodo N" + u + " -> Ocupados: " + Arrays.toString(ocupado) + " -> Color asignado: " + cr);


            resultado[u] = cr;
            for (cr = 0; cr < V; cr++) {
                if (!ocupado[cr]) break;
            }
            resultado[u] = cr;

            // Resetear para el siguiente nodo
            Arrays.fill(ocupado, false);
        }
        System.out.println("---------------------------------------------------------------------------------------");
        return resultado;
    }
}
