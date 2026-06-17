package ar.edu.unlar.prog3.tpcomparablecomparator.service;

import ar.edu.unlar.prog3.tpcomparablecomparator.exception.CriterioOrdenamientoInvalidoException;
import ar.edu.unlar.prog3.tpcomparablecomparator.exception.OrdenInvalidoException;
import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class EstudianteService {

    private final Map<String, Comparator<Estudiante>> estrategias;

    public EstudianteService() {
        Map<String, Comparator<Estudiante>> comparators = new LinkedHashMap<>();

        comparators.put("promedio", Comparator.comparing(Estudiante::getPromedio));
        comparators.put("edad", Comparator.comparing(Estudiante::getEdad));
        comparators.put("nombre", Comparator.comparing(Estudiante::getNombre));
        comparators.put("materiasAprobadas",
                Comparator.comparing(Estudiante::getCantidadMateriasAprobadas));
        comparators.put("legajo", Comparator.comparing(Estudiante::getLegajo));

        estrategias = Collections.unmodifiableMap(comparators);
    }

    public List<Estudiante> ordenar(
            List<Estudiante> lista,
            String sortBy,
            String order) {

        String criterioNormalizado = sortBy == null ? "" : sortBy.trim();
        String ordenNormalizado = normalizarOrden(order);

        Comparator<Estudiante> comparator = estrategias.get(criterioNormalizado);

        if (comparator == null) {
            throw new CriterioOrdenamientoInvalidoException(
                    sortBy,
                    getCriteriosAceptados()
            );
        }

        if (!ordenNormalizado.equals("asc") && !ordenNormalizado.equals("desc")) {
            throw new OrdenInvalidoException(order);
        }

        if (ordenNormalizado.equals("desc")) {
            comparator = comparator.reversed();
        }

        // El legajo siempre desempata en forma ascendente para obtener un resultado estable.
        if (!criterioNormalizado.equals("legajo")) {
            comparator = comparator.thenComparing(Estudiante::getLegajo);
        }

        List<Estudiante> resultado = new ArrayList<>(lista);
        resultado.sort(comparator);
        return resultado;
    }

    public List<String> getCriteriosAceptados() {
        return List.copyOf(estrategias.keySet());
    }

    private String normalizarOrden(String valor) {
        return valor == null ? "" : valor.trim().toLowerCase(Locale.ROOT);
    }
}
