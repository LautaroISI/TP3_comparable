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
