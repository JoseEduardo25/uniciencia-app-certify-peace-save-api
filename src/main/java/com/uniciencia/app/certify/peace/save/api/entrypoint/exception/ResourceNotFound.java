package com.uniciencia.app.certify.peace.save.api.entrypoint.exception;

public class ResourceNotFound extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ResourceNotFound(String message) {
        super("No se encontraron recursos con la siguiente información: ".concat(message).concat("\nNo existe en la BBDD."));
    }
}
