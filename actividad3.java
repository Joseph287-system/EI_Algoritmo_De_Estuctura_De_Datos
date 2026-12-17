
 // ==========================================
 // ACTIVIDAD 3: LISTA ENLAZADA
 // REGISTRO DE ESTUDIANTES
 // ==========================================

class Nodo {

    String nombre;
    int nota;
    Nodo siguiente;

    public Nodo(String nombre, int nota) {
        this.nombre = nombre;
        this.nota = nota;
        this.siguiente = null;
    }
}


// ==========================================
// CLASE LISTA ENLAZADA
// ==========================================

class ListaEnlazada {

    Nodo cabeza;

    // INSERTAR estudiante
    public void insertar(String nombre, int nota) {

        Nodo nuevo = new Nodo(nombre, nota);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {

            Nodo actual = cabeza;

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }

        System.out.println("Estudiante registrado: " + nombre);
    }


    // RECORRER lista
    public void recorrer() {

        System.out.println("\n--- LISTA DE ESTUDIANTES ---");

        Nodo actual = cabeza;

        if (actual == null) {
            System.out.println("Lista vacia.");
            return;
        }

        while (actual != null) {

            System.out.println(
                "Nombre: " + actual.nombre +
                " | Nota: " + actual.nota
            );

            actual = actual.siguiente;
        }
    }


    // BUSCAR estudiante
    public boolean buscar(String nombre) {

        Nodo actual = cabeza;

        while (actual != null) {

            if (actual.nombre.equalsIgnoreCase(nombre)) {

                System.out.println(
                    "Estudiante encontrado: " +
                    actual.nombre + " - Nota: " + actual.nota
                );

                return true;
            }

            actual = actual.siguiente;
        }

        System.out.println("Estudiante no encontrado.");

        return false;
    }


    // MODIFICAR nota
    public void modificar(String nombre, int nuevaNota) {

        Nodo actual = cabeza;

        while (actual != null) {

            if (actual.nombre.equalsIgnoreCase(nombre)) {

                System.out.println(
                    "Nota anterior: " + actual.nota
                );

                actual.nota = nuevaNota;

                System.out.println(
                    "Nota actualizada de " + nombre +
                    ": " + nuevaNota
                );

                return;
            }

            actual = actual.siguiente;
        }

        System.out.println("Estudiante no encontrado.");
    }


    // ELIMINAR estudiante
    public void eliminar(String nombre) {

        if (cabeza == null) {

            System.out.println("Lista vacia.");
            return;
        }

        if (cabeza.nombre.equalsIgnoreCase(nombre)) {

            cabeza = cabeza.siguiente;

            System.out.println(
                "Estudiante eliminado: " + nombre
            );

            return;
        }

        Nodo actual = cabeza;

        while (actual.siguiente != null) {

            if (actual.siguiente.nombre.equalsIgnoreCase(nombre)) {

                actual.siguiente = actual.siguiente.siguiente;

                System.out.println(
                    "Estudiante eliminado: " + nombre
                );

                return;
            }

            actual = actual.siguiente;
        }

        System.out.println("Estudiante no encontrado.");
    }
}


// ==========================================
// PROGRAMA PRINCIPAL
// ==========================================

public class Main {

    public static void main(String[] args) {

        ListaEnlazada lista = new ListaEnlazada();


        // INSERTAR estudiantes

        System.out.println("\n===== REGISTRO DE ESTUDIANTES =====");

        lista.insertar("Ana", 15);
        lista.insertar("Luis", 18);
        lista.insertar("Carlos", 14);
        lista.insertar("Maria", 17);


        // RECORRER lista

        System.out.println("\n===== RECORRER LISTA =====");

        lista.recorrer();


        // BUSCAR estudiante

        System.out.println("\n===== BUSQUEDA =====");

        lista.buscar("Luis");


        // MODIFICAR nota

        System.out.println("\n===== MODIFICACION =====");

        lista.modificar("Carlos", 19);


        // ELIMINAR estudiante

        System.out.println("\n===== ELIMINACION =====");

        lista.eliminar("Ana");


        // MOSTRAR lista final

        System.out.println("\n===== LISTA FINAL =====");

        lista.recorrer();


        System.out.println("\n===== PROGRAMA FINALIZADO =====");
    }
}
