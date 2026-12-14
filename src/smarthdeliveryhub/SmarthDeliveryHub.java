package smarthdeliveryhub;

import estaticas.GestorPuntosVector;
import estaticas.MatrizTiempos;

public class SmarthDeliveryHub {

    public static void main(String[] args) {
       System.out.println("=== SMARTDELIVERY / SMARTCAMPUS HUB ===");
        System.out.println("--- ACTIVIDAD 2: ESTRUCTURAS LINEALES ESTATICAS ---\n");

        // 1. Prueba de Vector (1D)
        GestorPuntosVector gestorPuntos = new GestorPuntosVector(5);
        gestorPuntos.agregarPunto("Sede Central", 12);
        gestorPuntos.agregarPunto("Campus Norte", 20);
        gestorPuntos.agregarPunto("Almacen Sur", 8);
        gestorPuntos.agregarPunto("Modulo Express", 15);

        System.out.println("Puntos registrados (orden original):");
        gestorPuntos.mostrarPuntos();

        int idxBuscado = gestorPuntos.buscarIndicePorNombre("Almacen Sur");
        System.out.println("\nIndice de 'Almacen Sur': " + idxBuscado);
        System.out.println("Puntos con atencion >= 15 min: " + gestorPuntos.contarPuntosConTiempoMayorIgual(15));

        gestorPuntos.ordenarPorTiempoAscendente();
        System.out.println("\nPuntos ordenados por tiempo de atencion (ascendente):");
        gestorPuntos.mostrarPuntos();

        // 2. Prueba de Matriz (2D)
        int totalPuntos = gestorPuntos.getCantidad();
        String[] etiquetas = new String[totalPuntos];
        for (int i = 0; i < totalPuntos; i++) {
            etiquetas[i] = gestorPuntos.getPunto(i);
        }

        MatrizTiempos matriz = new MatrizTiempos(totalPuntos);
        matriz.registrarTiempo(0, 1, 14.5);
        matriz.registrarTiempo(0, 2, 9.0);
        matriz.registrarTiempo(1, 2, 18.0);
        matriz.registrarTiempo(1, 3, 11.5);
        matriz.registrarTiempo(2, 3, 7.5);
        matriz.registrarTiempo(3, 0, 16.0);

        System.out.println("\nMatriz de tiempos directos (minutos):");
        matriz.imprimirMatriz(etiquetas);

        System.out.printf("\nTiempo total saliente desde %s: %.2f min%n", etiquetas[0], matriz.consolidarTiempoSalida(0));
        System.out.printf("Promedio general de tiempos validos: %.2f min%n", matriz.calcularPromedioGeneral());
        System.out.printf("Menor tiempo directo registrado: %.2f min%n", matriz.buscarMenorTiempoDirecto());
    }
}