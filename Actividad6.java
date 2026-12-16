import java.util.*;

/**
 * Evaluación Integral Final (30710) - Actividad 6
 * Caso: Unidad de Servicios Académicos
 *
 * Actividad 6: Grafo (lista de adyacencia) + BFS y DFS
 */
public class Actividad6 {

    // =========================
    // ACTIVIDAD 6
    // =========================

    /**
     * Grafo no dirigido representado con lista de adyacencia.
     * ady: nodo -> lista de vecinos
     */
    static class Grafo {
        private final Map<String, List<String>> ady = new LinkedHashMap<>();

        public void agregarNodo(String nodo) {
            ady.putIfAbsent(nodo, new ArrayList<>());
        }

        public void agregarArista(String a, String b) {
            agregarNodo(a);
            agregarNodo(b);
            ady.get(a).add(b);
            ady.get(b).add(a); // no dirigido
        }

        public Map<String, List<String>> getAdyacencia() {
            return ady;
        }

        /**
         * BFS (recorrido en anchura) usando cola.
         */
        public List<String> bfsRecorrido(String inicio) {
            List<String> orden = new ArrayList<>();
            if (!ady.containsKey(inicio)) return orden;

            Set<String> visitado = new HashSet<>();
            Queue<String> cola = new LinkedList<>();

            visitado.add(inicio);
            cola.offer(inicio); // encolar

            while (!cola.isEmpty()) {
                String actual = cola.poll(); // desencolar
                orden.add(actual);
                for (String vecino : ady.get(actual)) {
                    if (!visitado.contains(vecino)) {
                        visitado.add(vecino);
                        cola.offer(vecino);
                    }
                }
            }
            return orden;
        }

        /**
         * BFS para hallar la ruta con menos derivaciones (menos saltos).
         */
        public List<String> bfsRuta(String inicio, String destino) {
            List<String> vacia = new ArrayList<>();
            if (!ady.containsKey(inicio) || !ady.containsKey(destino)) return vacia;
            if (inicio.equals(destino)) {
                return new ArrayList<>(Collections.singletonList(inicio));
            }

            Set<String> visitado = new HashSet<>();
            Queue<List<String>> cola = new LinkedList<>();

            visitado.add(inicio);
            cola.offer(new ArrayList<>(Collections.singletonList(inicio)));

            while (!cola.isEmpty()) {
                List<String> camino = cola.poll();
                String actual = camino.get(camino.size() - 1);

                for (String vecino : ady.get(actual)) {
                    if (!visitado.contains(vecino)) {
                        List<String> nuevoCamino = new ArrayList<>(camino);
                        nuevoCamino.add(vecino);

                        if (vecino.equals(destino)) {
                            return nuevoCamino; // ruta encontrada
                        }

                        visitado.add(vecino);
                        cola.offer(nuevoCamino);
                    }
                }
            }
            return vacia; // no hay ruta
        }

        /**
         * DFS (recorrido en profundidad) usando recursión.
         */
        public List<String> dfsRecorrido(String inicio) {
            List<String> orden = new ArrayList<>();
            if (!ady.containsKey(inicio)) return orden;
            Set<String> visitado = new HashSet<>();
            dfs(inicio, visitado, orden);
            return orden;
        }

        private void dfs(String nodo, Set<String> visitado, List<String> orden) {
            visitado.add(nodo);
            orden.add(nodo);
            for (String vecino : ady.get(nodo)) {
                if (!visitado.contains(vecino)) {
                    dfs(vecino, visitado, orden); // llamada recursiva
                }
            }
        }
    }

    // =========================
    // DEMO
    // =========================
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("ACTIVIDAD 6 - GRAFOS Y BÚSQUEDA (BFS / DFS)");
        System.out.println("============================================================");

        Grafo g = new Grafo();
        g.agregarArista("Mesa de Partes", "Archivo");
        g.agregarArista("Mesa de Partes", "Caja");
        g.agregarArista("Archivo", "Secretaría Académica");
        g.agregarArista("Caja", "Secretaría Académica");
        g.agregarArista("Secretaría Académica", "Dirección");
        g.agregarArista("Dirección", "Bienestar");
        g.agregarArista("Archivo", "Bienestar");

        System.out.println("Representación: lista de adyacencia (grafo no dirigido)");
        for (Map.Entry<String, List<String>> entry : g.getAdyacencia().entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        String inicio = "Mesa de Partes";
        String destino = "Dirección";

        System.out.println();
        System.out.println("BFS recorrido desde '" + inicio + "':");
        System.out.println("  " + String.join(" -> ", g.bfsRecorrido(inicio)));

        System.out.println();
        System.out.println("DFS recorrido desde '" + inicio + "':");
        System.out.println("  " + String.join(" -> ", g.dfsRecorrido(inicio)));

        List<String> ruta = g.bfsRuta(inicio, destino);
        System.out.println();
        System.out.println("Ruta BFS (menos derivaciones) de '" + inicio + "' a '" + destino + "':");
        System.out.println("  " + String.join(" -> ", ruta));
        System.out.println("  Total de derivaciones: " + (ruta.size() - 1));

        System.out.println();
        System.out.println("Utilidad: BFS da la ruta con menos saltos para derivar un expediente;");
        System.out.println("DFS permite explorar toda la red de oficinas alcanzable.");
    }
}
