package ar.edu.unlar.prog3.tpcomparablecomparator.model;

import ar.edu.unlar.prog3.tpcomparablecomparator.util.DatosPrueba;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EstudianteComparableTest {

    @Test
    void debeOrdenarNaturalmentePorPromedioDescendente() {
        List<Estudiante> estudiantes = DatosPrueba.crearEstudiantes();

        estudiantes.sort(null);

        assertEquals(9.1, estudiantes.get(0).getPromedio());
        assertEquals(9.1, estudiantes.get(1).getPromedio());
        assertEquals(6.5, estudiantes.get(estudiantes.size() - 1).getPromedio());
    }
}
