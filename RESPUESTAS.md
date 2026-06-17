# RESPUESTAS — Trabajo Práctico Comparable y Comparator

## Pregunta 1

`Collections.sort(lista)` no compila porque se está usando la versión del método que no recibe un `Comparator`. Esa versión necesita que los elementos de la lista tengan un orden natural, es decir, que implementen `Comparable`.

En el ejercicio inicial, `EstudianteSinComparable` no implementa `Comparable<EstudianteSinComparable>` y, por lo tanto, no posee el método `compareTo()` que Java necesita para decidir qué objeto debe ir antes y cuál después. El contrato exigido por `Collections.sort()` es que el tipo de los elementos sea compatible con `Comparable<? super T>`.

## Pregunta 2

Elegí `promedio` como orden natural porque, dentro del dominio universitario planteado, representa de manera razonable el mérito académico general de un estudiante. Además, el enunciado establece que el orden natural debe ser descendente, de modo que quienes tienen mejor promedio aparezcan primero.

Si mañana se pidiera ordenar por `cantidadMateriasAprobadas`, no modificaría `compareTo()` solamente para cubrir ese caso. Cambiar el orden natural podría afectar cualquier parte del sistema que use `Collections.sort()`, `TreeSet`, `TreeMap` u otras estructuras que confíen en ese comportamiento. Para un criterio alternativo usaría un `Comparator<Estudiante>`, porque permite agregar nuevas formas de ordenar sin modificar la clase de dominio ni romper el comportamiento existente.

## Pregunta 3

`Comparable` permite definir un único orden natural. Si la clase tuviera que conocer cuatro formas diferentes de ordenar, terminaría acumulando decisiones que dependen del contexto y no de la responsabilidad principal de representar a un estudiante.

Esto afecta el principio de responsabilidad única (SRP), porque la clase tendría demasiados motivos para cambiar: cambios en los datos del estudiante y cambios en cada criterio de ordenamiento. También afecta el principio abierto/cerrado (OCP), ya que para agregar un nuevo criterio habría que modificar código existente. Los `Comparator` solucionan este problema porque cada estrategia vive fuera de la clase, puede agregarse sin cambiar `Estudiante` y puede seleccionarse según el contexto.

## Pregunta 4

Un `int` en Java tiene un rango limitado, desde `-2147483648` hasta `2147483647`. Hay overflow cuando una operación produce un resultado que queda fuera de ese rango. El valor no se agranda automáticamente: se desborda y vuelve a entrar por el extremo contrario, por lo que puede cambiar incluso de signo.

Con el truco de la resta, al comparar `Integer.MAX_VALUE` con `-1` se calcula `2147483647 - (-1)`, cuyo resultado matemático sería `2147483648`. Ese número no entra en un `int` y termina convertido en `-2147483648`. El comparator interpreta entonces que el valor máximo es menor que `-1`, lo cual es falso.

Esto rompe la regla de signo del contrato de `Comparator`: el resultado debe ser negativo, cero o positivo de acuerdo con el orden real de los elementos. También puede provocar inconsistencias de simetría y transitividad. `Integer.compare(a, b)` no resta ambos valores; realiza una comparación segura y devuelve `-1`, `0` o `1`, por eso no produce overflow.

## Pregunta 5

El `Map<String, Comparator<Estudiante>>` aplica el patrón **Strategy**. Cada `Comparator` representa una estrategia diferente para realizar la misma tarea: comparar dos estudiantes. El service selecciona la estrategia mediante la clave recibida en `sortBy` y después trabaja con ella a través de la interfaz común `Comparator<Estudiante>`.

Esto es polimorfismo porque el código invoca el mismo método `compare()` sin necesitar conocer cómo compara cada estrategia. Un comparator puede usar promedio, edad, nombre, materias aprobadas o legajo, pero todos se utilizan de la misma forma.

Es preferible a un `switch` o a una cadena de `if-else` porque separa responsabilidades, reduce la lógica procedural y facilita agregar criterios nuevos. Para incorporar otra estrategia alcanza con crear el comparator y registrarlo en el mapa, sin modificar el controller ni llenar el método de condiciones. De esta manera el diseño queda más cohesivo, extensible y cercano al principio abierto/cerrado.
