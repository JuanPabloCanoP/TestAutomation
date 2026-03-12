package com.prueba.certification.swaglabs.models;

/**
 * Modelo de datos que representa un producto del inventario de SwagLabs.
 */
public class Product {

    private final String name;
    private final String expectedPrice;
    private final String expectedDescription;

    public Product(String name, String expectedPrice, String expectedDescription) {
        this.name = name;
        this.expectedPrice = expectedPrice;
        this.expectedDescription = expectedDescription;
    }

    public String getName()                { return name;                }
    public String getExpectedPrice()       { return expectedPrice;       }
    public String getExpectedDescription() { return expectedDescription; }

    public static Product withName(String name) {
        return new Product(name, null, null);
    }
}
