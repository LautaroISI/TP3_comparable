package ar.edu.unlar.prog3.tpcomparablecomparator.comparator;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;

import java.util.Comparator;

public final class EstudianteComparators {

    private EstudianteComparators() {
    }

    // Ejercicio 4.1: lambda explícita e Integer.compare(), sin usar resta.
    public static final Comparator<Estudiante> POR_MATERIAS_ASCENDENTE =
            (e1, e2) -> Integer.compare(
                    e1.getCantidadMateriasAprobadas(),
                    e2.getCantidadMateriasAprobadas()
            );

    // Ejercicio 4.2: Comparator.comparing() y method references.
    public static final Comparator<Estudiante> POR_NOMBRE_ASCENDENTE =
            Comparator.comparing(Estudiante::getNombre);

    public static final Comparator<Estudiante> POR_EDAD_ASCENDENTE =
            Comparator.comparing(Estudiante::getEdad);

    // Comparador base para los ejercicios de composición.
    public static final Comparator<Estudiante> POR_PROMEDIO_DESCENDENTE =
            Comparator.comparing(Estudiante::getPromedio).reversed();

    // Ejercicio 5.1: promedio descendente y nombre ascendente para desempatar.
    public static final Comparator<Estudiante> POR_PROMEDIO_DESC_NOMBRE_ASC =
            POR_PROMEDIO_DESCENDENTE.thenComparing(POR_NOMBRE_ASCENDENTE);

    // Ejercicio 5.2: se obtiene el orden inverso sin reescribir la comparación.
    public static final Comparator<Estudiante> POR_PROMEDIO_ASCENDENTE =
            POR_PROMEDIO_DESCENDENTE.reversed();

    // Ejercicio 5.3: materias descendente y nombre ascendente para desempatar.
    public static final Comparator<Estudiante> POR_MATERIAS_DESC_NOMBRE_ASC =
            POR_MATERIAS_ASCENDENTE
                    .reversed()
                    .thenComparing(POR_NOMBRE_ASCENDENTE);
}
