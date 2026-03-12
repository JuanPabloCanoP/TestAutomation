package com.prueba.certification.swaglabs.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Localizadores de las páginas del proceso de Checkout.
 *
 * Paso 1 — Información del comprador: /v1/checkout-step-one.html
 * Paso 2 — Resumen del pedido:        /v1/checkout-step-two.html
 * Paso 3 — Confirmación de compra:    /v1/checkout-complete.html
 */
public class CheckoutPageUI {

    // ── Paso 1: Información del comprador ───────────────────────────────

    public static final Target FIRST_NAME = Target.the("campo Nombre")
            .located(By.id("first-name"));

    public static final Target LAST_NAME = Target.the("campo Apellido")
            .located(By.id("last-name"));

    public static final Target ZIP_CODE = Target.the("campo Código Postal")
            .located(By.id("postal-code"));

    public static final Target CONTINUE_BUTTON = Target.the("botón Continuar en checkout")
            .located(By.cssSelector("input.btn_primary"));

    public static final Target ERROR_MESSAGE_STEP1 = Target.the("mensaje de error en checkout")
            .located(By.cssSelector("[data-test='error']"));

    // ── Paso 2: Resumen del pedido ───────────────────────────────────────

    public static final Target FINISH_BUTTON = Target.the("botón Finalizar compra")
            .located(By.cssSelector("button[data-test='finish']"));

    // ── Paso 3: Confirmación ─────────────────────────────────────────────

    public static final Target ORDER_COMPLETE_HEADER = Target.the("encabezado de compra completada")
            .located(By.cssSelector(".complete-header"));
}
