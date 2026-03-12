package com.prueba.certification.swaglabs.exceptions;

/**
 * Excepción lanzada cuando el proceso de checkout falla o no puede completarse.
 */
public class CheckoutException extends RuntimeException {

    public CheckoutException(String message) {
        super(message);
    }

    public CheckoutException(String message, Throwable cause) {
        super(message, cause);
    }
}
