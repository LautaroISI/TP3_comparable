package ar.edu.unlar.prog3.tpcomparablecomparator.service;

import ar.edu.unlar.prog3.tpcomparablecomparator.exception.CriterioOrdenamientoInvalidoException;
import ar.edu.unlar.prog3.tpcomparablecomparator.exception.OrdenInvalidoException;
import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.util.DatosPrueba;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EstudianteServiceTest {

    private EstudianteService service;
    private List<Estudiante> estudiantes;

    @BeforeEach
    void setUp() {
        service = new EstudianteService();
        estudiantes = DatosPrueba.crearEstudiantes();
    }

    @Test
    void debeOrdenarPorPromedioDescendenteYDesempatarPorLegajo() {
        List<Estudiante> resultado = service.ordenar(
                estudiantes,
                "promedio",
                "desc"
        );

        assertEquals("LU-2024-004", resultado.get(0).getLegajo());
        assertEquals("LU-2024-005", resultado.get(1).getLegajo());
        assertEquals("LU-2024-009", resultado.get(resultado.size() - 1).getLegajo());
    }

    @Test
    void debeRechazarUnCriterioInexistente() {
        assertThrows(
                CriterioOrdenamientoInvalidoException.class,
                () -> service.ordenar(estudiantes, "colorFavorito", "asc")
        );
    }

    @Test
    void debeRechazarUnaDireccionDeOrdenInvalida() {
        assertThrows(
                OrdenInvalidoException.class,
                () -> service.ordenar(estudiantes, "promedio", "lateral")
        );
    }
}
