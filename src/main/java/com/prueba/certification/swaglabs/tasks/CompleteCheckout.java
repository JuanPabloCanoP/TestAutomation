package com.prueba.certification.swaglabs.tasks;

import com.prueba.certification.swaglabs.models.CheckoutData;
import com.prueba.certification.swaglabs.userinterface.CartPageUI;
import com.prueba.certification.swaglabs.userinterface.CheckoutPageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.thucydides.core.annotations.Step;

/**
 * Task: Completa el flujo de checkout desde el carrito hasta la confirmación.
 *
 * Flujo: Carrito → Paso 1 (datos) → Paso 2 (resumen) → Confirmación
 */
public class CompleteCheckout implements Task {

    private final CheckoutData checkoutData;

    public CompleteCheckout(CheckoutData checkoutData) {
        this.checkoutData = checkoutData;
    }

    @Override
    @Step("{0} completa el proceso de checkout")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPageUI.CHECKOUT_BUTTON),
                Enter.theValue(checkoutData.getFirstName()).into(CheckoutPageUI.FIRST_NAME),
                Enter.theValue(checkoutData.getLastName()).into(CheckoutPageUI.LAST_NAME),
                Enter.theValue(checkoutData.getZipCode()).into(CheckoutPageUI.ZIP_CODE),
                Click.on(CheckoutPageUI.CONTINUE_BUTTON),
                Click.on(CheckoutPageUI.FINISH_BUTTON)
        );
    }

    public static CompleteCheckout withDetails(String firstName, String lastName, String zipCode) {
        return Tasks.instrumented(CompleteCheckout.class,
                CheckoutData.of(firstName, lastName, zipCode));
    }
}
