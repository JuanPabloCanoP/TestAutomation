package com.prueba.certification.swaglabs.questions;

import com.prueba.certification.swaglabs.userinterface.InventoryPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/**
 * Question: Obtiene el texto de la descripción de un producto en el inventario.
 */
public class ItemDescription implements Question<String> {

    private final String itemName;

    public ItemDescription(String itemName) {
        this.itemName = itemName;
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(InventoryPageUI.itemDescription(itemName))
                .answeredBy(actor)
                .trim();
    }

    public static ItemDescription of(String itemName) {
        return new ItemDescription(itemName);
    }
}
