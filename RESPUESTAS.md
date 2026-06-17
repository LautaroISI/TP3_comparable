# RESPUESTAS — Trabajo Práctico Comparable y Comparator

## Pregunta 1

`Collections.sort(lista)` no compila porque se está usando la versión del método que no recibe un `Comparator`. Esa versión necesita que los elementos de la lista tengan un orden natural, es decir, que implementen `Comparable`.

En el ejercicio inicial, `EstudianteSinComparable` no implementa `Comparable<EstudianteSinComparable>` y, por lo tanto, no posee el método `compareTo()` que Java necesita para decidir qué objeto debe ir antes y cuál después. El contrato exigido por `Collections.sort()` es que el tipo de los elementos sea compatible con `Comparable<? super T>`.
