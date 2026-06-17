package ar.edu.unlar.prog3.tpcomparablecomparator.util;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;

import java.util.ArrayList;
import java.util.List;

public final class DatosPrueba {

    private DatosPrueba() {
    }

    public static List<Estudiante> crearEstudiantes() {
        return new ArrayList<>(List.of(
                new Estudiante("LU-2024-001", "Martín Quiroga", 8.5, 22, 18),
                new Estudiante("LU-2024-002", "Valeria Díaz", 8.5, 20, 15),
                new Estudiante("LU-2024-003", "Facundo Castro", 7.2, 24, 22),
                new Estudiante("LU-2024-004", "Camila Torres", 9.1, 21, 24),
                new Estudiante("LU-2024-005", "Lucas González", 9.1, 23, 24),
                new Estudiante("LU-2024-006", "Agustina López", 6.8, 19, 10),
                new Estudiante("LU-2024-007", "Nahuel Herrera", 7.5, 22, 14),
                new Estudiante("LU-2024-008", "Florencia Ríos", 8.9, 25, 20),
                new Estudiante("LU-2024-009", "Tomás Sosa", 6.5, 20, 12),
                new Estudiante("LU-2024-010", "Lucía Fernández", 7.8, 21, 16)
        ));
    }
}
