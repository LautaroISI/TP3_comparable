package ar.edu.unlar.prog3.tpcomparablecomparator.service;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.util.DatosPrueba;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EstudianteServiceParameterizedTest {

    private final EstudianteService service = new EstudianteService();

    @ParameterizedTest(name = "promedio {0} -> primero {1}")
    @CsvSource({
            "asc,  LU-2024-009",
            "desc, LU-2024-004"
    })
    void debeOrdenarPorPromedio(String order, String legajoEsperado) {
        verificarPrimerLegajo("promedio", order, legajoEsperado);
    }

    @ParameterizedTest(name = "edad {0} -> primero {1}")
    @CsvSource({
            "asc,  LU-2024-006",
            "desc, LU-2024-008"
    })
    void debeOrdenarPorEdad(String order, String legajoEsperado) {
        verificarPrimerLegajo("edad", order, legajoEsperado);
    }

    @ParameterizedTest(name = "materiasAprobadas {0} -> primero {1}")
    @CsvSource({
            "asc,  LU-2024-006",
            "desc, LU-2024-004"
    })
    void debeOrdenarPorMateriasAprobadas(String order, String legajoEsperado) {
        verificarPrimerLegajo("materiasAprobadas", order, legajoEsperado);
    }

    @ParameterizedTest(name = "legajo {0} -> primero {1}")
    @CsvSource({
            "asc,  LU-2024-001",
            "desc, LU-2024-010"
    })
    void debeOrdenarPorLegajo(String order, String legajoEsperado) {
        verificarPrimerLegajo("legajo", order, legajoEsperado);
    }

    private void verificarPrimerLegajo(
            String sortBy,
            String order,
            String legajoEsperado) {

        List<Estudiante> resultado = service.ordenar(
                DatosPrueba.crearEstudiantes(),
                sortBy,
                order
        );

        assertEquals(legajoEsperado, resultado.get(0).getLegajo());
    }
}
