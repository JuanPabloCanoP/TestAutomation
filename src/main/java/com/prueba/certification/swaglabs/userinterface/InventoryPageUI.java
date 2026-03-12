package com.prueba.certification.swaglabs.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Localizadores de la página de Inventario (catálogo de productos).
 * URL: https://www.saucedemo.com/v1/inventory.html
 */
public class InventoryPageUI {

    public static final Target CART_LINK = Target.the("ícono del carrito de compras")
            .located(By.cssSelector(".shopping_cart_link"));

    public static final Target CART_BADGE = Target.the("contador de ítems en el carrito")
            .located(By.cssSelector(".shopping_cart_badge"));

    /** Botón "ADD TO CART" de un artículo específico por su nombre visible. */
    public static Target addToCartButton(String productName) {
        return Target.the("botón 'Agregar al carrito' de: " + productName)
                .located(By.xpath(
                        "//div[contains(@class,'inventory_item')]" +
                        "[.//div[contains(@class,'inventory_item_name')" +
                        " and normalize-space(text())='" + productName + "']]" +
                        "//button[contains(@class,'btn_primary')]"
                ));
    }

    /** Precio de un artículo específico por su nombre visible. */
    public static Target itemPrice(String productName) {
        return Target.the("precio de: " + productName)
                .located(By.xpath(
                        "//div[contains(@class,'inventory_item')]" +
                        "[.//div[contains(@class,'inventory_item_name')" +
                        " and normalize-space(text())='" + productName + "']]" +
                        "//div[contains(@class,'inventory_item_price')]"
                ));
    }

    /** Descripción de un artículo específico por su nombre visible. */
    public static Target itemDescription(String productName) {
        return Target.the("descripción de: " + productName)
                .located(By.xpath(
                        "//div[contains(@class,'inventory_item')]" +
                        "[.//div[contains(@class,'inventory_item_name')" +
                        " and normalize-space(text())='" + productName + "']]" +
                        "//div[contains(@class,'inventory_item_desc')]"
                ));
    }
}
