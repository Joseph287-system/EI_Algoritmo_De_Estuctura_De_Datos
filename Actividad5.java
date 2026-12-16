import java.util.*;

/**
 * Evaluación Integral Final (30710) - Actividad 5
 * Caso: Unidad de Servicios Académicos
 *
 * Actividad 5: Recursividad (suma recursiva) + Ordenamiento recursivo (Quicksort)
 */
public class Actividad5 {

    // =========================
    // MODELO
    // =========================
    static class Solicitud {
        int id;
        String estudiante;
        int urgencia;    // 1=alta, 2=media, 3=baja
        int diasEspera;

        Solicitud(int id, String estudiante, int urgencia, int diasEspera) {
            this.id = id;
            this.estudiante = estudiante;
            this.urgencia = urgencia;
            this.diasEspera = diasEspera;
        }

        @Override
        public String toString() {
            return "ID " + id + " | " + String.format("%-12s", estudiante)
                    + " | urgencia=" + urgencia + " | espera=" + diasEspera + " días";
        }
    }

    // =========================
    // ACTIVIDAD 5
    // =========================

    /**
     * Suma recursiva de un arreglo.
     * Caso base: i == lista.length -> retorna 0
     * Llamada recursiva: lista[i] + sumaRecursiva(lista, i + 1)
     */
    public static int sumaRecursiva(int[] lista, int i) {
        if (i == lista.length) { // caso base
            return 0;
        }
        return lista[i] + sumaRecursiva(lista, i + 1); // llamada recursiva
    }

    /**
     * Quicksort recursivo.
     * Ordena por urgencia ascendente y, ante empate, por días de espera descendente.
     * Caso base: lista.size() <= 1
     * Llamadas recursivas: quicksort(menores) y quicksort(mayores)
     */
    public static List<Solicitud> quicksort(List<Solicitud> lista) {
        if (lista.size() <= 1) { // caso base
            return new ArrayList<>(lista);
        }

        Solicitud pivote = lista.get(lista.size() / 2);
        List<Solicitud> menores = new ArrayList<>();
        List<Solicitud> iguales = new ArrayList<>();
        List<Solicitud> mayores = new ArrayList<>();

        for (Solicitud x : lista) {
            int cmp = comparar(x, pivote);
            if (cmp < 0) {
                menores.add(x);
            } else if (cmp == 0) {
                iguales.add(x);
            } else {
                mayores.add(x);
            }
        }

        // Llamadas recursivas
        List<Solicitud> resultado = new ArrayList<>();
        resultado.addAll(quicksort(menores));
        resultado.addAll(iguales);
        resultado.addAll(quicksort(mayores));
        return resultado;
    }

    // Comparación por urgencia asc, diasEspera desc
    private static int comparar(Solicitud a, Solicitud b) {
        if (a.urgencia != b.urgencia) {
            return Integer.compare(a.urgencia, b.urgencia); // menor urgencia primero (1 es alta)
        }
        return Integer.compare(b.diasEspera, a.diasEspera); // mayor espera primero
    }

    // =========================
    // DEMO
    // =========================
    public static void main(String[] args) {
        List<Solicitud> solicitudes = Arrays.asList(
                new Solicitud(101, "María Pérez", 2, 1),
                new Solicitud(102, "Juan Torres", 1, 2),
                new Solicitud(103, "Lucía Rojas", 3, 4),
                new Solicitud(104, "Carlos Díaz", 1, 5),
                new Solicitud(105, "Ana Vega", 2, 3)
        );

        System.out.println("============================================================");
        System.out.println("ACTIVIDAD 5 - RECURSIVIDAD Y ORDENAMIENTO RECURSIVO");
        System.out.println("============================================================");

        int[] esperas = new int[solicitudes.size()];
        for (int i = 0; i < solicitudes.size(); i++) {
            esperas[i] = solicitudes.get(i).diasEspera;
        }
        System.out.println("Días de espera: " + Arrays.toString(esperas));
        System.out.println("Suma recursiva de días de espera: " + sumaRecursiva(esperas, 0));
        System.out.println("Caso base: i == lista.length -> retorna 0");
        System.out.println("Llamada recursiva: lista[i] + sumaRecursiva(lista, i+1)");

        System.out.println();
        System.out.println("Quicksort recursivo (urgencia asc, dias_espera desc):");
        List<Solicitud> ordenadas = quicksort(new ArrayList<>(solicitudes));
        for (Solicitud s : ordenadas) {
            System.out.println("  " + s);
        }
        System.out.println("Caso base: lista.size() <= 1");
        System.out.println("Llamadas recursivas: quicksort(menores) + iguales + quicksort(mayores)");
    }
}
