package com.prueba.certification.swaglabs.exceptions;

/**
 * Excepción lanzada cuando un producto solicitado no existe en el inventario.
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String productName) {
        super("El producto '" + productName + "' no fue encontrado en el inventario.");
    }
}
