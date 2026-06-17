package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import ar.edu.unlar.prog3.tpcomparablecomparator.comparator.EstudianteComparators;
import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.util.DatosPrueba;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DemoComparators {

    public static void main(String[] args) {
        probarComparator("MATERIAS APROBADAS ASCENDENTE",
                EstudianteComparators.POR_MATERIAS_ASCENDENTE);

        probarComparator("NOMBRE ALFABÉTICO",
                EstudianteComparators.POR_NOMBRE_ASCENDENTE);

        probarComparator("EDAD ASCENDENTE",
                EstudianteComparators.POR_EDAD_ASCENDENTE);

        probarComparator("PROMEDIO DESCENDENTE + NOMBRE ASCENDENTE",
                EstudianteComparators.POR_PROMEDIO_DESC_NOMBRE_ASC);

        probarComparator("PROMEDIO ASCENDENTE USANDO reversed()",
                EstudianteComparators.POR_PROMEDIO_ASCENDENTE);

        probarComparator("MATERIAS DESCENDENTE + NOMBRE ASCENDENTE",
                EstudianteComparators.POR_MATERIAS_DESC_NOMBRE_ASC);

        demostrarOverflow();
    }

    private static void probarComparator(String titulo, Comparator<Estudiante> comparator) {
        List<Estudiante> copia = new ArrayList<>(DatosPrueba.crearEstudiantes());
        copia.sort(comparator);
        mostrar(titulo, copia);
    }

    private static void demostrarOverflow() {
        Estudiante edadMaxima = new Estudiante(
                "LU-MAX", "Edad máxima", 0.0, Integer.MAX_VALUE, 0);
        Estudiante edadNegativa = new Estudiante(
                "LU-NEG", "Edad negativa", 0.0, -1, 0);

        Comparator<Estudiante> restaTramposa =
                (e1, e2) -> e1.getEdad() - e2.getEdad();

        Comparator<Estudiante> comparacionCorrecta =
                (e1, e2) -> Integer.compare(e1.getEdad(), e2.getEdad());

        List<Estudiante> ordenIncorrecto = new ArrayList<>(List.of(edadMaxima, edadNegativa));
        ordenIncorrecto.sort(restaTramposa);

        List<Estudiante> ordenCorrecto = new ArrayList<>(List.of(edadMaxima, edadNegativa));
        ordenCorrecto.sort(comparacionCorrecta);

        mostrar("RESULTADO INCORRECTO CON RESTA", ordenIncorrecto);
        mostrar("RESULTADO CORRECTO CON Integer.compare()", ordenCorrecto);
    }

    private static void mostrar(String titulo, List<Estudiante> estudiantes) {
        System.out.println("\n=== " + titulo + " ===");
        estudiantes.forEach(estudiante ->
                System.out.printf(
                        "%-12s | %-20s | prom: %4.1f | edad: %11d | materias: %2d%n",
                        estudiante.getLegajo(),
                        estudiante.getNombre(),
                        estudiante.getPromedio(),
                        estudiante.getEdad(),
                        estudiante.getCantidadMateriasAprobadas()
                ));
    }
}
