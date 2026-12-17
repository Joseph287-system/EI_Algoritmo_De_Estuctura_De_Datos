# EI_Algoritmo_De_Estuctura_De_Datos

# SmartDelivery / SmartCampus Hub — Evaluación Integral Final

## 1. Planteamiento del problema y modelado inicial (Actividad 1)

### Problema real y contexto
En operaciones de reparto, asistencia o gestión de puntos dentro de una red definida (locales, estaciones, sedes o módulos), las solicitudes llegan con distintos tiempos de atención, distancias o costos entre ubicaciones y niveles de prioridad. Sin una estructura organizada desde el inicio, resulta difícil consultar tiempos base, ordenar puntos por carga/tiempo o consolidar métricas operativas antes de aplicar rutas complejas, colas de atención o modelos de decisión.

**SmartDelivery / SmartCampus Hub** plantea un sistema integrador en Java (desarrollado en Apache NetBeans) para gestionar los puntos operativos, registrar tiempos base entre ubicaciones y preparar el modelo de datos que conecta con estructuras dinámicas, pilas/colas, recursividad, grafos y árboles de decisión.

### Datos de entrada
* **Catálogo de puntos/estaciones:** nombres o identificadores de cada punto (`String[]`) y su tiempo estimado de atención en minutos (`int[]`).
* **Tabla de tiempos directos:** valores numéricos (`double[][]`) que representan el tiempo o costo base de desplazamiento desde un punto `origen` (fila) hacia un punto `destino` (columna).
* **Parámetros de consulta y análisis:** umbral de tiempo para conteo, nombre de punto para búsqueda y criterios de ordenamiento o consolidación.

### Restricciones
* El modelado estático inicial trabaja sobre una capacidad máxima definida `N` para el arreglo de puntos y una matriz cuadrada de tamaño `N x N`.
* Todo acceso por índice debe validarse (`0 <= indice < cantidad` o `< size`) para prevenir `ArrayIndexOutOfBoundsException`.
* El desplazamiento de un punto hacia sí mismo (`i == j`) se fija en `0.0`, y las conexiones directas no habilitadas se marcan con un valor centinela (`-1.0` / `N/A`).
* No se aceptan nombres vacíos ni tiempos negativos.

### Procesos principales
1. **Registro y validación:** incorporar puntos y tiempos base verificando límites y datos válidos.
2. **Consulta y búsqueda:** ubicar un punto por nombre y obtener su índice o tiempo asociado.
3. **Conteo y ordenamiento:** contar puntos que cumplen un umbral de tiempo y ordenar los registros según criterio.
4. **Consolidación y análisis matricial:** sumar tiempos salientes por punto de origen, calcular el promedio general de tiempos válidos y detectar el menor tiempo directo.

### Salida esperada
* Listados ordenados o consultados de puntos con sus respectivos tiempos de atención.
* Matriz de tiempos formateada por origen y destino.
* Métricas consolidadas y resúmenes de análisis (totales por origen, promedio general y menor tiempo directo) que sirven como base para las siguientes etapas del sistema.

### Pertinencia de arreglos y matrices en el modelado inicial
* **Arreglo unidimensional (Vector):** resulta ideal cuando se gestiona una secuencia contigua de elementos con acceso directo por posición en tiempo constante $O(1)$ y un tamaño acotado en la etapa inicial.
* **Arreglo bidimensional (Matriz):** modela de forma natural una relación tabular `origen x destino` de dimensión fija, permitiendo consultar o actualizar cualquier cruce `[i][j]` en $O(1)$ con una estructura compacta y clara.

---

## 2. Estructuras lineales estáticas en Java (Actividad 2)

Implementadas en el paquete `com.smartdelivery.estaticas` dentro del proyecto de **Apache NetBeans**:

* **Vector (`GestorPuntosVector.java`):** almacena de forma paralela `puntos` (`String[]`) y `tiemposAtencionMin` (`int[]`) junto con el contador `cantidad`. Soporta agregar puntos, buscar por nombre, contar puntos sobre un umbral de tiempo, ordenar por tiempo de atención y mostrar el listado.
* **Matriz (`MatrizTiempos.java`):** almacena los tiempos directos entre puntos en `double[][] matriz` (`size x size`). Soporta inicializar diagonales/rutas no disponibles, registrar tiempos entre origen y destino, consolidar el tiempo total de salida de un origen, calcular el promedio general de tiempos válidos, hallar el menor tiempo directo e imprimir la tabla.

### Eficiencia básica de las operaciones implementadas

| Estructura | Operación | Complejidad temporal | Complejidad espacial auxiliar | Justificación breve |
| :--- | :--- | :---: | :---: | :--- |
| **Vector** | Agregar punto al final | $O(1)$ | $O(1)$ | Inserción directa en `cantidad` sin desplazar elementos. |
| **Vector** | Búsqueda por nombre / Conteo por umbral | $O(n)$ | $O(1)$ | Recorre hasta $n$ elementos registrados en el peor caso. |
| **Vector** | Ordenamiento por tiempo | $O(n^2)$ | $O(1)$ | Bucles anidados sobre $n$ elementos ordenando *in-place*. |
| **Matriz** | Registrar / consultar celda `[i][j]` | $O(1)$ | $O(1)$ | Acceso directo por índices de fila y columna. |
| **Matriz** | Consolidar tiempos de un origen (fila) | $O(n)$ | $O(1)$ | Recorre las $n$ columnas correspondientes al punto de origen. |
| **Matriz** | Promedio general / Menor tiempo directo | $O(n^2)$ | $O(1)$ | Recorre las $n \times n$ celdas de la matriz. |


## 3.  ESTRUCTURAS LINEALES DINÁMICAS  (ACTIVIDAD 3).

#### 3.1. Planteamiento del problema
En una institución educativa se necesita desarrollar un pequeño sistema que permita registrar y administrar las notas de los estudiantes.
El sistema debe permitir agregar nuevos estudiantes, consultar sus notas, modificarlas y eliminar registros cuando sea necesario.
Para resolver este problema utilizaremos una lista enlazada simple, debido a que la cantidad de estudiantes registrados puede aumentar o disminuir durante la ejecución del programa.

ejecución del programa.
Ana	15
Luis	18
Carlos	14
maria	17


#### 3.2 Inserción de estudiantes
Permite agregar un nuevo estudiante al final de la lista.
Ejemplo: registramos a Ana, Luis, Carlos y María.


##### 3.3 Recorrido de la lista
Permite mostrar todos los estudiantes registrados.
El programa comienza desde cabeza y utiliza un ciclo while para visitar cada nodo.

##### 3.4 Búsqueda de estudiantes
Permite encontrar un estudiante utilizando su nombre.
Ejemplo: buscamos a Luis.
El programa comienza desde el primer nodo y compara los nombres uno por uno.
Cuando encuentra a Luis, muestra su información y termina la búsqueda.

##### 3.5  Modificación de notas
Permite actualizar la nota de un estudiante existente.
Ejemplo:
•	Nombre: Carlos.
•	Nota anterior: 14.
•	Nueva nota: 19.
El programa busca a Carlos y modifica directamente el valor almacenado en su nodo.

#####  3.6 Eliminación de estudiantes
Permite retirar un estudiante de la lista.
Ejemplo: eliminamos a Ana.
El programa identifica el nodo que contiene su nombre y actualiza las referencias para que el nodo anterior apunte al siguiente.
En el caso de eliminar al primer estudiante, se actualiza directamente la variable cabeza

<img width="502" height="696" alt="image" src="https://github.com/user-attachments/assets/913fcdc3-1221-4c2d-b66c-64e68d92a2b7" />


##### 3.7 Justificación 
Se eligió una lista enlazada simple porque permite administrar los registros de estudiantes sin establecer una cantidad fija de elementos.
Cada estudiante se almacena en un nodo que contiene su nombre, su nota y una referencia al siguiente nodo.
Esta estructura permite realizar las operaciones de inserción, recorrido, búsqueda, modificación y eliminación de manera dinámica.
Además, se adapta al problema planteado porque la cantidad de estudiantes puede aumentar o disminuir según las necesidades de la institución educativa.


## 4   Estructuras LIFO y FIFO (Actividad4)


#### 4.1 LIFO Y FIFO
Trabajaremos con dos ejemplos independientes:
1.	Pila LIFO: historial de acciones administrativas de una empresa.
2.	Cola FIFO: atención de documentos enviados a una impresora de oficina.

    #### Escenario 1: Implementación de la pila LIFO

Situación planteada: historial de acciones administrativas.

Una empresa necesita registrar las diferentes acciones que realiza el administrador dentro de su sistema. Por ejemplo, registrar un proveedor, actualizar información o aprobar una orden de compra.
Para organizar estas acciones se implementa una pila, donde cada nueva operación se almacena en la parte superior.

¿Por qué utilizamos LIFO?

LIFO significa Last In, First Out (último en entrar, primero en salir).
Esto significa que la última acción registrada será la primera en retirarse del historial.
Para nuestro ejemplo utilizaremos los siguientes valores:

Código	Acción administrativa

10	Registrar proveedor

20	Actualizar proveedor

30	Aprobar orden de compra

 
Operaciones implementadas

•	PUSH: permite agregar una nueva acción a la pila.

•	POP: permite retirar la última acción registrada.

•	MOSTRAR: permite visualizar las acciones almacenadas.

•	TOPE: indica la posición del último elemento ingresado.

<img width="496" height="601" alt="image" src="https://github.com/user-attachments/assets/bc32f726-6665-4917-8d49-dd420de2ba49" />

#### Escenario 2: Implementación de la cola FIFO

Situación planteada: administración de documentos pendientes de impresión.
En una oficina, diferentes trabajadores envían documentos a una impresora. El sistema necesita organizar estos documentos para que sean procesados respetando el orden en que fueron recibidos.

Para resolver esta situación se implementa una cola FIFO.

¿Por qué utilizamos FIFO?
FIFO significa First In, First Out (primero en entrar, primero en salir).
Esto significa que el primer documento registrado será el primero en imprimirse.
Para nuestro ejemplo utilizaremos los siguientes valores:
<img width="886" height="181" alt="image" src="https://github.com/user-attachments/assets/c99e335d-38c7-42da-bdd3-4ef17ea3a60f" />

Operaciones implementadas
•	ENCOLAR: permite agregar un documento al final de la cola.

•	DESENCOLAR: permite retirar el primer documento de la cola.

•	MOSTRAR: permite visualizar los documentos pendientes.

•	FRENTE: indica la posición del primer documento pendiente.

•	REAR: indica la posición del último documento registrado

<img width="372" height="425" alt="image" src="https://github.com/user-attachments/assets/07eea0a8-29be-46b3-b24b-d050514a8486" />



## 4.2 . ¿Por qué utilizamos una estructura y no la otra?
La selección depende de las necesidades de cada escenario.
En el historial administrativo utilizamos una pila LIFO porque necesitamos retirar primero la última acción registrada. Si utilizáramos una cola FIFO, se retiraría primero la acción más antigua y no se respetaría el orden inverso.

En cambio, para la impresión de documentos utilizamos una cola FIFO porque necesitamos procesar los documentos según su orden de llegada. 
Por lo tanto, cada estructura cumple una función específica dentro de su respectivo escenario.

#### Actividad 5 - Recursividad y ordenamiento recursivo

## 5.1 Operación recursiva vinculada al problema
Problema: calcular el total acumulado de días de espera de las solicitudes pendientes, para medir el atraso del servicio.
Datos de ejemplo (días de espera): [1, 2, 4, 5, 3]
Pseudocódigo
FUNCION SumaRecursiva(lista, i, n): ENTERO
    // Caso base: si el índice llegó al final, no hay nada que sumar
    SI i = n ENTONCES
        RETORNAR 0
    FIN SI
    // Llamada recursiva: suma el elemento actual + la suma del resto
    RETORNAR lista[i] + SumaRecursiva(lista, i + 1, n)
FIN FUNCION
Implementación (Java)
/**
 * Caso base: i == lista.length -> retorna 0
 * Llamada recursiva: lista[i] + sumaRecursiva(lista, i + 1)
 */
public static int sumaRecursiva(int[] lista, int i) {
    if (i == lista.length) { // caso base
        return 0;
    }
    return lista[i] + sumaRecursiva(lista, i + 1); // llamada recursiva
}
Funcionamiento (traza)
Para [1, 2, 4, 5, 3]:
sumaRecursiva(lista, 0) = 1 + sumaRecursiva(lista, 1)
sumaRecursiva(lista, 1) = 2 + sumaRecursiva(lista, 2)
sumaRecursiva(lista, 2) = 4 + sumaRecursiva(lista, 3)
sumaRecursiva(lista, 3) = 5 + sumaRecursiva(lista, 4)
sumaRecursiva(lista, 4) = 3 + sumaRecursiva(lista, 5)
sumaRecursiva(lista, 5) = 0  ← caso base
Retorno: 1+2+4+5+3+0 = 15
Caso base: i == lista.length (se recorrió todo el arreglo).
Llamada recursiva: sumaRecursiva(lista, i + 1).
Utilidad en el problema: obtiene una métrica de atraso total para priorizar la atención.

## 5.2 Algoritmo recursivo de ordenamiento (Quicksort)
Problema: ordenar las solicitudes por urgencia (ascendente: 1=alta primero) y, ante empate, por días de espera (descendente: más espera primero), para definir el orden de atención.
Pseudocódigo
FUNCION Quicksort(lista): LISTA
    SI Longitud(lista) <= 1 ENTONCES        // caso base
        RETORNAR lista
    FIN SI

    pivote <- lista[Longitud(lista) / 2]
    menores <- []; iguales <- []; mayores <- []

    PARA CADA x EN lista HACER
        SI (x.urgencia, -x.dias_espera) < (pivote.urgencia, -pivote.dias_espera) ENTONCES
            Agregar(menores, x)
        SINO SI es igual ENTONCES
            Agregar(iguales, x)
        SINO
            Agregar(mayores, x)
        FIN SI
    FIN PARA

    // Llamadas recursivas
    RETORNAR Concatenar(Quicksort(menores), iguales, Quicksort(mayores))
FIN FUNCION
Implementación (Java)
public static List<Solicitud> quicksort(List<Solicitud> lista) {
    if (lista.size() <= 1) { // caso base
        return new ArrayList<>(lista);
    }

    Solicitud pivote = lista.get(lista.size() / 2);
    List<Solicitud> menores = new ArrayList<>();
    List<Solicitud> iguales = new ArrayList<>();
    List<Solicitud> mayores = new ArrayList<>();

    for (Solicitud x : lista) {
        int cmp = comparar(x, pivote); // urgencia asc, diasEspera desc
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

// Comparación: urgencia ascendente, diasEspera descendente
private static int comparar(Solicitud a, Solicitud b) {
    if (a.urgencia != b.urgencia) {
        return Integer.compare(a.urgencia, b.urgencia);
    }
    return Integer.compare(b.diasEspera, a.diasEspera);
}
Funcionamiento
Caso base: si la lista tiene 0 o 1 elemento, ya está ordenada.
Se elige un pivote (elemento central).
Se particiona en menores, iguales y mayores según la clave (urgencia, espera).
Se ordenan recursivamente menores y mayores.
Se concatenan: quicksort(menores) + iguales + quicksort(mayores).
Caso base: lista.size() <= 1.
Llamadas recursivas: quicksort(menores) y quicksort(mayores).
Eficiencia: promedio O(n log n); peor caso O(n^2) (pivote desfavorable).
Ejemplo de salida
Entrada: (101, urgencia=2, espera=1), (102,1,2), (103,3,4), (104,1,5), (105,2,3)
Salida ordenada:
104 (urgencia=1, espera=5)
102 (urgencia=1, espera=2)
105 (urgencia=2, espera=3)
101 (urgencia=2, espera=1)
103 (urgencia=3, espera=4)


#### Actividad 6 - Grafos y búsqueda

## 6.1 Modelado del problema como grafo
Se modela el mapa de oficinas de la Unidad de Servicios Académicos para decidir la derivación de expedientes entre áreas.
Nodos (vértices): Mesa de Partes, Archivo, Caja, Secretaría Académica, Dirección, Bienestar.
Aristas: conexiones/derivaciones posibles (grafo no dirigido).
Representación elegida: lista de adyacencia (Map<String, List<String>>), eficiente para grafos dispersos y adecuada para recorrer vecinos en BFS/DFS.
Mesa de Partes       -> [Archivo, Caja]
Archivo              -> [Mesa de Partes, Secretaría Académica, Bienestar]
Caja                 -> [Mesa de Partes, Secretaría Académica]
Secretaría Académica -> [Archivo, Caja, Dirección]
Dirección            -> [Secretaría Académica, Bienestar]
Bienestar            -> [Dirección, Archivo]

## 6.2 BFS (Breadth-First Search) - recorrido en anchura
Estructura auxiliar: cola (Queue).
Lógica: visita el nodo inicial, luego sus vecinos, luego los vecinos de los vecinos (por niveles).
Utilidad: encuentra la ruta con menos derivaciones (menos saltos) en un grafo no ponderado.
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

## 6.3 DFS (Depth-First Search) - recorrido en profundidad
Estructura auxiliar: pila implícita de la recursión.
Lógica: avanza por un camino hasta el fondo antes de retroceder.
Utilidad: explorar completamente la red de oficinas alcanzable.
public void dfs(String nodo, Set<String> visitado, List<String> orden) {
    visitado.add(nodo);
    orden.add(nodo);
    for (String vecino : ady.get(nodo)) {
        if (!visitado.contains(vecino)) {
            dfs(vecino, visitado, orden); // llamada recursiva
        }
    }
}

## 6.4 Resultado y utilidad
BFS recorrido (desde Mesa de Partes): Mesa de Partes -> Archivo -> Caja -> Secretaría Académica -> Bienestar -> Dirección.
DFS recorrido (desde Mesa de Partes): Mesa de Partes -> Archivo -> Secretaría Académica -> Caja -> Dirección -> Bienestar.
Ruta BFS (menos derivaciones) Mesa de Partes -> Dirección: Mesa de Partes -> Archivo -> Secretaría Académica -> Dirección (3 derivaciones).
Utilidad en el caso: BFS permite derivar un expediente por la ruta con menos saltos; DFS permite explorar toda la red de oficinas alcanzable.



#### ACTIVIDAD 7. Árbol o decisión basada en IA básica
Objetivo: Implementar un sistema de decisiones que permita clasificar o recomendar una acción según las características de los datos ingresados.

Propuesta aplicada: Sistema inteligente de recomendación de productos para un negocio.

El sistema analizará la disponibilidad del producto, su demanda y su nivel de ventas para recomendar una acción.
## 7.1. Funcionamiento del árbol de decisión

INICIO: Analizar producto

¿Tiene suficiente stock?

SÍ
¿Tiene alta demanda?

Recomendar mantener o aumentar stock.

NO
Stock insuficiente

Recomendar reabastecimiento.



## 7.2. Relación con la inteligencia artificial básica
El árbol de decisión representa un modelo básico de clasificación utilizado en inteligencia artificial. Su funcionamiento consiste en evaluar condiciones y seguir diferentes caminos hasta obtener un resultado.
En nuestro sistema, permite analizar la información de los productos y generar recomendaciones automáticas para facilitar la toma de decisiones.

## 7.3. Decisión que produce el sistema
- Si el producto tiene suficiente stock y alta demanda: recomienda mantener o aumentar el inventario.
- Si tiene suficiente stock y baja demanda: recomienda controlar las compras.
- Si tiene stock insuficiente: recomienda realizar un nuevo pedido.

#### ACTIVIDAD 8. Integración final y sustentación
## 8.1. Integración del sistema
El proyecto debe integrar las estructuras de datos desarrolladas durante el curso:
Estructura	Aplicación en el sistema
Arreglos	Almacenar productos.
Listas enlazadas	Registrar productos dinámicamente.
Pilas (LIFO)	Controlar el historial de operaciones.
Colas (FIFO)	Administrar pedidos pendientes.
Recursividad	Recorrer estructuras de datos.
Grafos	Representar conexiones o rutas.
Árboles	Generar recomendaciones.
IA básica	Apoyar decisiones automáticas.

## 8.3. Conclusión
El desarrollo del proyecto integrador permitió aplicar los conocimientos adquiridos durante el curso de Estructuras de Datos. Mediante la implementación de estructuras estáticas y dinámicas, pilas, colas, recursividad, grafos y árboles, se construyó una solución orientada a resolver un problema real.

Asimismo, la incorporación de un árbol de decisión permitió demostrar cómo la inteligencia artificial básica puede contribuir a la clasificación de información y a la toma de decisiones. Finalmente, el proyecto permitió comprender la importancia de seleccionar estructuras adecuadas para optimizar el rendimiento y el consumo de recursos.

Link del video: https://youtu.be/qanAZ0Tvf7g?si=Hp9q1M5qa3UPPOId
