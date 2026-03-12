package com.prueba.certification.swaglabs.questions;

import com.prueba.certification.swaglabs.userinterface.CheckoutPageUI;
import com.prueba.certification.swaglabs.utils.Constants;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/**
 * Question: Verifica si la compra fue completada exitosamente revisando
 * el encabezado de confirmación en la última página del checkout.
 */
public class PurchaseConfirmation implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        String headerText = Text.of(CheckoutPageUI.ORDER_COMPLETE_HEADER)
                .answeredBy(actor)
                .trim()
                .toUpperCase();
        return headerText.contains(Constants.ORDER_CONFIRMATION);
    }

    public static PurchaseConfirmation status() {
        return new PurchaseConfirmation();
    }
}
