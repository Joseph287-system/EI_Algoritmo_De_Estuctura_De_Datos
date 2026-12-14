package estaticas;

public class MatrizTiempos {
    private final double[][] matriz; // [origen][destino] en minutos
    private final int size;
    private static final double SIN_RUTA = -1.0;

    public MatrizTiempos(int size) {
        this.size = Math.max(0, size);
        this.matriz = new double[this.size][this.size];
        inicializar();
    }

    private void inicializar() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matriz[i][j] = (i == j) ? 0.0 : SIN_RUTA;
            }
        }
    }

    // Almacenamiento de tiempo directo entre dos puntos (O(1))
    public boolean registrarTiempo(int origen, int destino, double minutos) {
        if (!indicesValidos(origen, destino) || minutos < 0) {
            return false;
        }
        if (origen == destino) {
            matriz[origen][destino] = 0.0;
            return true;
        }
        matriz[origen][destino] = minutos;
        return true;
    }

    // Consolidacion: suma total de tiempos salientes desde un punto origen (O(n))
    public double consolidarTiempoSalida(int origen) {
        if (origen < 0 || origen >= size) {
            return -1.0;
        }
        double total = 0.0;
        for (int j = 0; j < size; j++) {
            if (origen != j && matriz[origen][j] >= 0) {
                total += matriz[origen][j];
            }
        }
        return total;
    }

    // Analisis: promedio de tiempos validos en toda la matriz (O(n^2))
    public double calcularPromedioGeneral() {
        double suma = 0.0;
        int conteo = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i != j && matriz[i][j] >= 0) {
                    suma += matriz[i][j];
                    conteo++;
                }
            }
        }
        return (conteo == 0) ? 0.0 : suma / conteo;
    }

    // Busqueda del menor tiempo directo positivo (O(n^2))
    public double buscarMenorTiempoDirecto() {
        double menor = Double.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i != j && matriz[i][j] > 0 && matriz[i][j] < menor) {
                    menor = matriz[i][j];
                }
            }
        }
        return (menor == Double.POSITIVE_INFINITY) ? -1.0 : menor;
    }

    public void imprimirMatriz(String[] etiquetas) {
        if (size == 0 || etiquetas == null || etiquetas.length < size) {
            System.out.println("No hay datos suficientes para imprimir la matriz.");
            return;
        }
        System.out.printf("%-18s", "Origen\\Destino");
        for (int j = 0; j < size; j++) {
            System.out.printf("%-16s", etiquetas[j]);
        }
        System.out.println();

        for (int i = 0; i < size; i++) {
            System.out.printf("%-18s", etiquetas[i]);
            for (int j = 0; j < size; j++) {
                if (matriz[i][j] < 0) {
                    System.out.printf("%-16s", "N/A");
                } else {
                    System.out.printf("%-16.1f", matriz[i][j]);
                }
            }
            System.out.println();
        }
    }

    private boolean indicesValidos(int i, int j) {
        return i >= 0 && i < size && j >= 0 && j < size;
    }
}