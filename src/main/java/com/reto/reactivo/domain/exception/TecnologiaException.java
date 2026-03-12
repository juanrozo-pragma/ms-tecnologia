package com.reto.reactivo.domain.exception;

public class TecnologiaException extends RuntimeException {

    public TecnologiaException(String message) {
        super(message);
    }

    public TecnologiaException(String message, Throwable cause) {
        super(message, cause);
    }
}
