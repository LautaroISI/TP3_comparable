package ar.edu.unlar.prog3.tpcomparablecomparator.dto;

import java.util.List;

public record ErrorOrdenResponse(
        String error,
        String ordenRecibido,
        List<String> ordenesAceptados) {
}
