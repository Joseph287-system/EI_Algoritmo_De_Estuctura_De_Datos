# Evaluación Integral Final - Actividad 5 (Java)

**Curso:** Algoritmo y Estructura de Datos Basados en Inteligencia Artificial (30710)  
**Caso:** Sistema Inteligente de Atención y Priorización de Solicitudes (Unidad de Servicios Académicos)

---

## Actividad 5 - Recursividad y ordenamiento recursivo

### 5.1 Operación recursiva vinculada al problema

**Problema:** calcular el total acumulado de días de espera de las solicitudes pendientes, para medir el atraso del servicio.

**Datos de ejemplo (días de espera):** `[1, 2, 4, 5, 3]`

#### Pseudocódigo
```text
FUNCION SumaRecursiva(lista, i, n): ENTERO
    // Caso base: si el índice llegó al final, no hay nada que sumar
    SI i = n ENTONCES
        RETORNAR 0
    FIN SI
    // Llamada recursiva: suma el elemento actual + la suma del resto
    RETORNAR lista[i] + SumaRecursiva(lista, i + 1, n)
FIN FUNCION
```

#### Implementación (Java)
```java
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
```

#### Funcionamiento (traza)
Para `[1, 2, 4, 5, 3]`:
- `sumaRecursiva(lista, 0) = 1 + sumaRecursiva(lista, 1)`
- `sumaRecursiva(lista, 1) = 2 + sumaRecursiva(lista, 2)`
- `sumaRecursiva(lista, 2) = 4 + sumaRecursiva(lista, 3)`
- `sumaRecursiva(lista, 3) = 5 + sumaRecursiva(lista, 4)`
- `sumaRecursiva(lista, 4) = 3 + sumaRecursiva(lista, 5)`
- `sumaRecursiva(lista, 5) = 0`  ← **caso base**
- Retorno: `1+2+4+5+3+0 = 15`

**Caso base:** `i == lista.length` (se recorrió todo el arreglo).  
**Llamada recursiva:** `sumaRecursiva(lista, i + 1)`.  
**Utilidad en el problema:** obtiene una métrica de atraso total para priorizar la atención.

---

### 5.2 Algoritmo recursivo de ordenamiento (Quicksort)

**Problema:** ordenar las solicitudes por **urgencia** (ascendente: 1=alta primero) y, ante empate, por **días de espera** (descendente: más espera primero), para definir el orden de atención.

#### Pseudocódigo
```text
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
```

#### Implementación (Java)
```java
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
```

#### Funcionamiento
1. **Caso base:** si la lista tiene 0 o 1 elemento, ya está ordenada.
2. Se elige un **pivote** (elemento central).
3. Se particiona en menores, iguales y mayores según la clave (urgencia, espera).
4. Se ordenan recursivamente `menores` y `mayores`.
5. Se concatenan: `quicksort(menores) + iguales + quicksort(mayores)`.

**Caso base:** `lista.size() <= 1`.  
**Llamadas recursivas:** `quicksort(menores)` y `quicksort(mayores)`.  
**Eficiencia:** promedio O(n log n); peor caso O(n^2) (pivote desfavorable).

#### Ejemplo de salida
Entrada: (101, urgencia=2, espera=1), (102,1,2), (103,3,4), (104,1,5), (105,2,3)  
Salida ordenada:
- 104 (urgencia=1, espera=5)
- 102 (urgencia=1, espera=2)
- 105 (urgencia=2, espera=3)
- 101 (urgencia=2, espera=1)
- 103 (urgencia=3, espera=4)

---

## Código ejecutable
Archivo: `Actividad5.java` (en la carpeta `Evaluacion_Integral_Final/`).

Compilar y ejecutar:
```bash
javac Actividad5.java
java Actividad5
```
