package com.prueba.certification.swaglabs.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Localizadores de la página del Carrito de Compras.
 * URL: https://www.saucedemo.com/v1/cart.html
 */
public class CartPageUI {

    public static final Target CHECKOUT_BUTTON = Target.the("botón Checkout")
            .located(By.cssSelector(".checkout_button"));

    public static final Target CONTINUE_SHOPPING_BUTTON = Target.the("botón Continuar comprando")
            .located(By.cssSelector(".btn_secondary"));

    /** Botón REMOVE de un artículo específico dentro del carrito. */
    public static Target removeButton(String productName) {
        return Target.the("botón eliminar: " + productName)
                .located(By.xpath(
                        "//div[contains(@class,'cart_item')]" +
                        "[.//div[contains(@class,'inventory_item_name')" +
                        " and normalize-space(text())='" + productName + "']]" +
                        "//button[contains(@class,'cart_button')]"
                ));
    }
}
