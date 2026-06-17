package ar.edu.unlar.prog3.tpcomparablecomparator.exception;

import java.util.List;

public class OrdenInvalidoException extends RuntimeException {

    private final String ordenRecibido;
    private final List<String> ordenesAceptados;

    public OrdenInvalidoException(String ordenRecibido) {
        super("Dirección de orden no válida: " + ordenRecibido);
        this.ordenRecibido = ordenRecibido;
        this.ordenesAceptados = List.of("asc", "desc");
    }

    public String getOrdenRecibido() {
        return ordenRecibido;
    }

    public List<String> getOrdenesAceptados() {
        return ordenesAceptados;
    }
}
