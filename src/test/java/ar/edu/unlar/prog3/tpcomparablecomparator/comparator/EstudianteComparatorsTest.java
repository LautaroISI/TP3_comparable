package ar.edu.unlar.prog3.tpcomparablecomparator.comparator;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.util.DatosPrueba;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EstudianteComparatorsTest {

    @Test
    void debeDesempatarPromedioPorNombreAscendente() {
        List<Estudiante> estudiantes = DatosPrueba.crearEstudiantes();

        estudiantes.sort(EstudianteComparators.POR_PROMEDIO_DESC_NOMBRE_ASC);

        assertEquals("Camila Torres", estudiantes.get(0).getNombre());
        assertEquals("Lucas González", estudiantes.get(1).getNombre());
        assertEquals("Martín Quiroga", estudiantes.get(3).getNombre());
        assertEquals("Valeria Díaz", estudiantes.get(4).getNombre());
    }

    @Test
    void debeInvertirElOrdenDePromedioConReversed() {
        List<Estudiante> estudiantes = DatosPrueba.crearEstudiantes();

        estudiantes.sort(EstudianteComparators.POR_PROMEDIO_ASCENDENTE);

        assertEquals(6.5, estudiantes.get(0).getPromedio());
        assertEquals(9.1, estudiantes.get(estudiantes.size() - 1).getPromedio());
    }

    @Test
    void laRestaDebeMostrarUnOrdenIncorrectoPorOverflow() {
        Estudiante edadMaxima = new Estudiante(
                "LU-MAX", "Edad máxima", 0.0, Integer.MAX_VALUE, 0);
        Estudiante edadNegativa = new Estudiante(
                "LU-NEG", "Edad negativa", 0.0, -1, 0);

        Comparator<Estudiante> restaTramposa =
                (e1, e2) -> e1.getEdad() - e2.getEdad();

        List<Estudiante> estudiantes = new ArrayList<>(List.of(edadMaxima, edadNegativa));
        estudiantes.sort(restaTramposa);

        // El menor debería ser -1, pero queda primero Integer.MAX_VALUE.
        assertEquals(Integer.MAX_VALUE, estudiantes.get(0).getEdad());
        assertTrue(restaTramposa.compare(edadMaxima, edadNegativa) < 0);
    }

    @Test
    void integerCompareDebeEvitarElOverflowYOrdenarCorrectamente() {
        Estudiante edadMaxima = new Estudiante(
                "LU-MAX", "Edad máxima", 0.0, Integer.MAX_VALUE, 0);
        Estudiante edadNegativa = new Estudiante(
                "LU-NEG", "Edad negativa", 0.0, -1, 0);

        Comparator<Estudiante> comparatorCorrecto =
                (e1, e2) -> Integer.compare(e1.getEdad(), e2.getEdad());

        List<Estudiante> estudiantes = new ArrayList<>(List.of(edadMaxima, edadNegativa));
        estudiantes.sort(comparatorCorrecto);

        assertEquals(-1, estudiantes.get(0).getEdad());
        assertEquals(Integer.MAX_VALUE, estudiantes.get(1).getEdad());
    }
}
