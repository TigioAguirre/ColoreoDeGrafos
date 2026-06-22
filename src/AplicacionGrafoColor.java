import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AplicacionGrafoColor extends JFrame {

    private JTextField txtCantidadNodos;
    private JPanel panelCoordenadas;
    private JTextArea txtAristas;
    private ArrayList<JTextField> camposX;
    private ArrayList<JTextField> camposY;

    public AplicacionGrafoColor() {
        setTitle("Configuración del Grafo");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR: Cantidad de Nodos ---
        JPanel panelTop = new JPanel(new FlowLayout());
        panelTop.add(new JLabel("Cantidad de Nodos:"));
        txtCantidadNodos = new JTextField(5);
        panelTop.add(txtCantidadNodos);
        JButton btnSetNodos = new JButton("Confirmar");
        panelTop.add(btnSetNodos);
        add(panelTop, BorderLayout.NORTH);

        // --- PANEL CENTRAL: Coordenadas y Aristas ---
        JPanel panelCentro = new JPanel(new BorderLayout());

        panelCoordenadas = new JPanel();
        panelCoordenadas.setLayout(new BoxLayout(panelCoordenadas, BoxLayout.Y_AXIS));
        JScrollPane scrollCoordenadas = new JScrollPane(panelCoordenadas);
        scrollCoordenadas.setBorder(BorderFactory.createTitledBorder("Ubicaciones (X, Y)"));
        panelCentro.add(scrollCoordenadas, BorderLayout.CENTER);

        txtAristas = new JTextArea(5, 20);
        JScrollPane scrollAristas = new JScrollPane(txtAristas);
        scrollAristas.setBorder(BorderFactory.createTitledBorder("Aristas (Ej: 0-1, un par por línea)"));
        panelCentro.add(scrollAristas, BorderLayout.SOUTH);

        add(panelCentro, BorderLayout.CENTER);

        // --- PANEL INFERIOR: Botones ---
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 5, 5));

        JButton btnPrecargar = new JButton("Precargar ejemplo (10 nodos)");
        btnPrecargar.setFont(new Font("Arial", Font.PLAIN, 12));
        btnPrecargar.setBackground(new Color(70, 130, 180));
        btnPrecargar.setForeground(Color.WHITE);
        btnPrecargar.setOpaque(true);
        panelBotones.add(btnPrecargar);

        JButton btnGenerar = new JButton("Generar Grafo");
        btnGenerar.setFont(new Font("Arial", Font.BOLD, 14));
        panelBotones.add(btnGenerar);

        add(panelBotones, BorderLayout.SOUTH);

        // --- EVENTOS ---
        btnSetNodos.addActionListener(e -> generarCamposCoordenadas());
        btnGenerar.addActionListener(e -> construirYMostrarGrafo());
        btnPrecargar.addActionListener(e -> precargarDatos());
    }

    private void generarCamposCoordenadas() {
        try {
            int n = Integer.parseInt(txtCantidadNodos.getText());
            panelCoordenadas.removeAll();
            camposX = new ArrayList<>();
            camposY = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT));
                fila.add(new JLabel("Nodo " + i + " -> X:"));
                JTextField x = new JTextField(4);
                fila.add(x);
                camposX.add(x);

                fila.add(new JLabel("Y:"));
                JTextField y = new JTextField(4);
                fila.add(y);
                camposY.add(y);

                panelCoordenadas.add(fila);
            }
            panelCoordenadas.revalidate();
            panelCoordenadas.repaint();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido.");
        }
    }

    private void precargarDatos() {
        // Coordenadas predefinidas para 10 nodos
        int[] xs = {800, 700, 900, 600, 1000, 500, 1100, 400, 1200, 300};
        int[] ys = {400, 100, 400,  50, 200, 500,  800, 300,  600,  30};

        // 1. Poner la cantidad de nodos y generar los campos
        txtCantidadNodos.setText("10");
        generarCamposCoordenadas();

        // 2. Rellenar coordenadas
        for (int i = 0; i < xs.length; i++) {
            camposX.get(i).setText(String.valueOf(xs[i]));
            camposY.get(i).setText(String.valueOf(ys[i]));
        }

        // 3. Rellenar aristas
        String aristas =
            "0-1\n0-2\n0-3\n0-4\n0-5\n0-6\n0-7\n0-8\n0-9\n" +
            "2-9\n2-6\n7-3\n7-4\n4-6\n4-1\n3-5\n3-1\n5-1\n5-6\n6-8\n5-7\n7-9";
        txtAristas.setText(aristas);
    }

    private void construirYMostrarGrafo() {
        try {
            int n = camposX.size();
            if (n == 0) return;

            ArrayList<Nodo> listaNodos = new ArrayList<>();
            GrafoLogica grafo = new GrafoLogica(n);

            // 1. Crear nodos con sus coordenadas
            for (int i = 0; i < n; i++) {
                int x = Integer.parseInt(camposX.get(i).getText());
                int y = Integer.parseInt(camposY.get(i).getText());
                listaNodos.add(new Nodo(i, "N" + i, x, y));
            }

            // 2. Leer aristas
            ArrayList<Arista> listaAristas = new ArrayList<>();
            String[] lineas = txtAristas.getText().split("\n");
            for (String linea : lineas) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split("-");
                if (partes.length == 2) {
                    int origen = Integer.parseInt(partes[0].trim());
                    int destino = Integer.parseInt(partes[1].trim());

                    grafo.agregarArista(origen, destino);

                    Nodo n1 = listaNodos.get(origen);
                    Nodo n2 = listaNodos.get(destino);
                    listaAristas.add(new Arista((int) n1.getX(), (int) n1.getY(),
                                                (int) n2.getX(), (int) n2.getY()));
                }
            }

            // 3. Colorear el grafo
            int[] coloresAsignados = grafo.colorear();

            // 4. Mostrar en pantalla completa
            SwingUtilities.invokeLater(() -> {
                JFrame ventanaGrafo = new JFrame("Grafo Coloreado");
                ventanaGrafo.setExtendedState(JFrame.MAXIMIZED_BOTH);
                ventanaGrafo.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                LienzoGrafo lienzo = new LienzoGrafo(listaNodos, listaAristas, coloresAsignados);
                ventanaGrafo.add(lienzo);
                ventanaGrafo.setVisible(true);
            });

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en los datos ingresados. Verifique coordenadas y aristas.");
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AplicacionGrafoColor().setVisible(true));
    }
}

