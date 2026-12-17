
// ==========================================
// ACTIVIDAD 4: ESTRUCTURAS LIFO Y FIFO
// ==========================================


// ==========================================
// 1. PILA LIFO
// HISTORIAL ADMINISTRATIVO
// ==========================================

class Pila {

    int[] pila = new int[5];
    int tope = -1;

    // PUSH: agregar elemento
    void push(int dato) {

        if (tope == 4) {
            System.out.println("Pila llena");
            return;
        }

        tope++;

        pila[tope] = dato;

        System.out.println("Accion registrada: " + dato);
    }

    // POP: retirar ultimo elemento
    void pop() {

        if (tope == -1) {
            System.out.println("Pila vacia");
            return;
        }

        System.out.println("Accion retirada: " + pila[tope]);

        tope--;
    }

    // MOSTRAR pila
    void mostrar() {

        System.out.println("\nHistorial administrativo:");

        if (tope == -1) {
            System.out.println("No hay acciones registradas.");
            return;
        }

        for (int i = tope; i >= 0; i--) {
            System.out.println(pila[i]);
        }
    }
}


// ==========================================
// 2. COLA FIFO
// DOCUMENTOS DE IMPRESION
// ==========================================

class Cola {

    int[] cola = new int[5];

    int frente = -1;
    int rear = -1;

    // ENCOLAR: agregar elemento
    void encolar(int dato) {

        if (rear == 4) {
            System.out.println("Cola llena");
            return;
        }

        if (frente == -1) {
            frente = 0;
        }

        rear++;

        cola[rear] = dato;

        System.out.println("Documento agregado: " + dato);
    }

    // DESENCOLAR: retirar primer elemento
    void desencolar() {

        if (frente == -1 || frente > rear) {
            System.out.println("Cola vacia");
            return;
        }

        System.out.println("Documento impreso: " + cola[frente]);

        frente++;

        if (frente > rear) {
            frente = -1;
            rear = -1;
        }
    }

    // MOSTRAR cola
    void mostrar() {

        System.out.println("\nDocumentos pendientes:");

        if (frente == -1) {
            System.out.println("No hay documentos.");
            return;
        }

        for (int i = frente; i <= rear; i++) {
            System.out.println(cola[i]);
        }
    }
}


// ==========================================
// PROGRAMA PRINCIPAL
// ==========================================

public class Main {

    public static void main(String[] args) {


        // ==================================
        // ACTIVIDAD 4 - PILA LIFO
        // ==================================

        System.out.println("\n==============================");
        System.out.println("       PILA LIFO");
        System.out.println("==============================");

        Pila historial = new Pila();

        // Registrar acciones administrativas
        historial.push(10);
        historial.push(20);
        historial.push(30);

        // Mostrar historial
        historial.mostrar();

        // Retirar ultima accion
        System.out.println("\nDeshacer ultima accion:");

        historial.pop();

        // Mostrar historial actualizado
        historial.mostrar();


        // ==================================
        // ACTIVIDAD 4 - COLA FIFO
        // ==================================

        System.out.println("\n==============================");
        System.out.println("       COLA FIFO");
        System.out.println("==============================");

        Cola impresora = new Cola();

        // Registrar documentos
        impresora.encolar(100);
        impresora.encolar(200);
        impresora.encolar(300);

        // Mostrar documentos
        impresora.mostrar();

        // Imprimir primer documento
        System.out.println("\nProcesando impresion:");

        impresora.desencolar();

        // Mostrar documentos restantes
        impresora.mostrar();


        // ==================================
        // FIN DEL PROGRAMA
        // ==================================

        System.out.println("\n==============================");
        System.out.println("     PROGRAMA FINALIZADO");
        System.out.println("==============================");
    }
}
