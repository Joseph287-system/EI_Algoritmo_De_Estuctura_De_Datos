# Evaluación Integral Final - Actividad 6 (Java)

**Curso:** Algoritmo y Estructura de Datos Basados en Inteligencia Artificial (30710)  
**Caso:** Sistema Inteligente de Atención y Priorización de Solicitudes (Unidad de Servicios Académicos)

---

## Actividad 6 - Grafos y búsqueda

### 6.1 Modelado del problema como grafo

Se modela el mapa de oficinas de la Unidad de Servicios Académicos para decidir la **derivación de expedientes** entre áreas.

- **Nodos (vértices):** Mesa de Partes, Archivo, Caja, Secretaría Académica, Dirección, Bienestar.
- **Aristas:** conexiones/derivaciones posibles (grafo **no dirigido**).
- **Representación elegida:** **lista de adyacencia** (`Map<String, List<String>>`), eficiente para grafos dispersos y adecuada para recorrer vecinos en BFS/DFS.

```text
Mesa de Partes       -> [Archivo, Caja]
Archivo              -> [Mesa de Partes, Secretaría Académica, Bienestar]
Caja                 -> [Mesa de Partes, Secretaría Académica]
Secretaría Académica -> [Archivo, Caja, Dirección]
Dirección            -> [Secretaría Académica, Bienestar]
Bienestar            -> [Dirección, Archivo]
```

### 6.2 BFS (Breadth-First Search) - recorrido en anchura
- **Estructura auxiliar:** cola (`Queue`).
- **Lógica:** visita el nodo inicial, luego sus vecinos, luego los vecinos de los vecinos (por niveles).
- **Utilidad:** encuentra la ruta con **menos derivaciones** (menos saltos) en un grafo no ponderado.

```java
public List<String> bfsRuta(String inicio, String destino) {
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
                    return nuevoCamino; // ruta encontrada (mínima en saltos)
                }

                visitado.add(vecino);
                cola.offer(nuevoCamino);
            }
        }
    }
    return new ArrayList<>(); // no hay ruta
}
```

### 6.3 DFS (Depth-First Search) - recorrido en profundidad
- **Estructura auxiliar:** pila implícita de la recursión.
- **Lógica:** avanza por un camino hasta el fondo antes de retroceder.
- **Utilidad:** explorar completamente la red de oficinas alcanzable.

```java
public void dfs(String nodo, Set<String> visitado, List<String> orden) {
    visitado.add(nodo);
    orden.add(nodo);
    for (String vecino : ady.get(nodo)) {
        if (!visitado.contains(vecino)) {
            dfs(vecino, visitado, orden); // llamada recursiva
        }
    }
}
```

### 6.4 Resultado y utilidad
- **BFS recorrido (desde Mesa de Partes):** Mesa de Partes -> Archivo -> Caja -> Secretaría Académica -> Bienestar -> Dirección.
- **DFS recorrido (desde Mesa de Partes):** Mesa de Partes -> Archivo -> Secretaría Académica -> Caja -> Dirección -> Bienestar.
- **Ruta BFS (menos derivaciones) Mesa de Partes -> Dirección:** `Mesa de Partes -> Archivo -> Secretaría Académica -> Dirección` (**3 derivaciones**).

**Utilidad en el caso:** BFS permite derivar un expediente por la ruta con menos saltos; DFS permite explorar toda la red de oficinas alcanzable.

---

## Código ejecutable
Archivo: `Actividad6.java` (en la carpeta `Evaluacion_Integral_Final/`).

Compilar y ejecutar:
```bash
javac Actividad6.java
java Actividad6
```
