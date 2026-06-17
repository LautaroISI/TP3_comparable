package ar.edu.unlar.prog3.tpcomparablecomparator.repository;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.util.DatosPrueba;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EstudianteRepository {

    private final List<Estudiante> estudiantes = new ArrayList<>();

    @PostConstruct
    public void cargarDatosIniciales() {
        estudiantes.clear();
        estudiantes.addAll(DatosPrueba.crearEstudiantes());
    }

    public List<Estudiante> findAll() {
        // Se devuelve una copia para evitar que un ordenamiento modifique el repositorio.
        return new ArrayList<>(estudiantes);
    }
}
