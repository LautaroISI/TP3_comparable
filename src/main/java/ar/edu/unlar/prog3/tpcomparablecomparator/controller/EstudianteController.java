package ar.edu.unlar.prog3.tpcomparablecomparator.controller;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.repository.EstudianteRepository;
import ar.edu.unlar.prog3.tpcomparablecomparator.service.EstudianteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteRepository repository;
    private final EstudianteService service;

    public EstudianteController(
            EstudianteRepository repository,
            EstudianteService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping
    public List<Estudiante> obtenerEstudiantes(
            @RequestParam(defaultValue = "promedio") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {

        return service.ordenar(repository.findAll(), sortBy, order);
    }
}
