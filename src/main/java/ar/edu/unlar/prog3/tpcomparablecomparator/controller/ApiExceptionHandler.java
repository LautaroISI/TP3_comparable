package ar.edu.unlar.prog3.tpcomparablecomparator.controller;

import ar.edu.unlar.prog3.tpcomparablecomparator.dto.ErrorCriterioResponse;
import ar.edu.unlar.prog3.tpcomparablecomparator.dto.ErrorOrdenResponse;
import ar.edu.unlar.prog3.tpcomparablecomparator.exception.CriterioOrdenamientoInvalidoException;
import ar.edu.unlar.prog3.tpcomparablecomparator.exception.OrdenInvalidoException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(CriterioOrdenamientoInvalidoException.class)
    public ResponseEntity<ErrorCriterioResponse> manejarCriterioInvalido(
            CriterioOrdenamientoInvalidoException exception) {

        ErrorCriterioResponse response = new ErrorCriterioResponse(
                "Criterio de ordenamiento no válido",
                exception.getCriterioRecibido(),
                exception.getCriteriosAceptados()
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(OrdenInvalidoException.class)
    public ResponseEntity<ErrorOrdenResponse> manejarOrdenInvalido(
            OrdenInvalidoException exception) {

        ErrorOrdenResponse response = new ErrorOrdenResponse(
                "Dirección de orden no válida",
                exception.getOrdenRecibido(),
                exception.getOrdenesAceptados()
        );

        return ResponseEntity.badRequest().body(response);
    }
}
