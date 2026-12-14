package estaticas;

public class GestorPuntosVector {
    private final String[] puntos;
    private final int[] tiemposAtencionMin;
    private int cantidad;

    public GestorPuntosVector(int capacidad) {
        int cap = Math.max(0, capacidad);
        this.puntos = new String[cap];
        this.tiemposAtencionMin = new int[cap];
        this.cantidad = 0;
    }

    // Almacenamiento al final del vector (O(1))
    public boolean agregarPunto(String nombre, int tiempoMin) {
        if (cantidad >= puntos.length || nombre == null || nombre.isBlank() || tiempoMin < 0) {
            return false;
        }
        puntos[cantidad] = nombre.trim();
        tiemposAtencionMin[cantidad] = tiempoMin;
        cantidad++;
        return true;
    }

    // Busqueda secuencial por nombre (O(n))
    public int buscarIndicePorNombre(String nombreBuscado) {
        if (nombreBuscado == null) {
            return -1;
        }
        String objetivo = nombreBuscado.trim();
        for (int i = 0; i < cantidad; i++) {
            if (puntos[i].equalsIgnoreCase(objetivo)) {
                return i;
            }
        }
        return -1;
    }

    // Conteo de puntos con tiempo mayor o igual al umbral (O(n))
    public int contarPuntosConTiempoMayorIgual(int umbralMin) {
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (tiemposAtencionMin[i] >= umbralMin) {
                contador++;
            }
        }
        return contador;
    }

    // Ordenamiento ascendente por tiempo de atencion (O(n^2))
    public void ordenarPorTiempoAscendente() {
        for (int i = 0; i < cantidad - 1; i++) {
            int indiceMin = i;
            for (int j = i + 1; j < cantidad; j++) {
                if (tiemposAtencionMin[j] < tiemposAtencionMin[indiceMin]) {
                    indiceMin = j;
                }
            }
            if (indiceMin != i) {
                int tempTiempo = tiemposAtencionMin[i];
                tiemposAtencionMin[i] = tiemposAtencionMin[indiceMin];
                tiemposAtencionMin[indiceMin] = tempTiempo;

                String tempPunto = puntos[i];
                puntos[i] = puntos[indiceMin];
                puntos[indiceMin] = tempPunto;
            }
        }
    }

    // Recorrido y muestra en consola (O(n))
    public void mostrarPuntos() {
        if (cantidad == 0) {
            System.out.println("No hay puntos registrados.");
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            System.out.println((i + 1) + ". " + puntos[i] + " -> " + tiemposAtencionMin[i] + " min");
        }
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getPunto(int index) {
        if (index >= 0 && index < cantidad) {
            return puntos[index];
        }
        return null;
    }
}