package com.prueba.certification.swaglabs.tasks;

import com.prueba.certification.swaglabs.userinterface.InventoryPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.thucydides.core.annotations.Step;

/**
 * Task: Hace clic en "ADD TO CART" del artículo indicado en la página de inventario.
 */
public class AddItemToCart implements Task {

    private final String itemName;

    public AddItemToCart(String itemName) {
        this.itemName = itemName;
    }

    @Override
    @Step("{0} agrega al carrito: '#itemName'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InventoryPageUI.addToCartButton(itemName))
        );
    }

    public static AddItemToCart named(String itemName) {
        return Tasks.instrumented(AddItemToCart.class, itemName);
    }
}
