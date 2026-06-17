package ar.edu.unlar.prog3.tpcomparablecomparator.dto;

import java.util.List;

public record ErrorCriterioResponse(
        String error,
        String criterioRecibido,
        List<String> criteriosAceptados) {
}
