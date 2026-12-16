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


##  ESTRUCTURAS LINEALES DINÁMICAS  (ACTIVIDAD 3).
3.1. Planteamiento del problema
En una institución educativa se necesita desarrollar un pequeño sistema que permita registrar y administrar las notas de los estudiantes.
El sistema debe permitir agregar nuevos estudiantes, consultar sus notas, modificarlas y eliminar registros cuando sea necesario.
Para resolver este problema utilizaremos una lista enlazada simple, debido a que la cantidad de estudiantes registrados puede aumentar o disminuir durante la ejecución del programa.



