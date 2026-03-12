package com.prueba.certification.swaglabs.tasks;

import com.prueba.certification.swaglabs.userinterface.InventoryPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.thucydides.core.annotations.Step;

/**
 * Task: Hace clic en el ícono del carrito para navegar a la página del carrito.
 */
public class NavigateToCart implements Task {

    @Override
    @Step("{0} navega al carrito de compras")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InventoryPageUI.CART_LINK)
        );
    }

    public static NavigateToCart now() {
        return Tasks.instrumented(NavigateToCart.class);
    }
}
