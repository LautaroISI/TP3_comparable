package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.util.DatosPrueba;

import java.util.Collections;
import java.util.List;

public class DemoOrdenNatural {

    public static void main(String[] args) {
        List<Estudiante> estudiantes = DatosPrueba.crearEstudiantes();

        mostrar("ANTES DE ORDENAR", estudiantes);

        Collections.sort(estudiantes);

        mostrar("DESPUÉS DE ORDENAR POR PROMEDIO DESCENDENTE", estudiantes);
    }

    private static void mostrar(String titulo, List<Estudiante> estudiantes) {
        System.out.println("\n=== " + titulo + " ===");
        estudiantes.forEach(estudiante ->
                System.out.printf("%-12s | %-20s | promedio: %.1f%n",
                        estudiante.getLegajo(),
                        estudiante.getNombre(),
                        estudiante.getPromedio()));
    }
}
