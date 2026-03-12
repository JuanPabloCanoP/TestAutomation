package com.prueba.certification.swaglabs.questions;

import com.prueba.certification.swaglabs.userinterface.InventoryPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/**
 * Question: Obtiene el precio visible de un producto en el inventario.
 * Ejemplo de respuesta: "$29.99"
 */
public class ItemPrice implements Question<String> {

    private final String itemName;

    public ItemPrice(String itemName) {
        this.itemName = itemName;
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(InventoryPageUI.itemPrice(itemName))
                .answeredBy(actor)
                .trim();
    }

    public static ItemPrice of(String itemName) {
        return new ItemPrice(itemName);
    }
}
