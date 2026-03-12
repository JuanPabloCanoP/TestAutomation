package com.prueba.certification.swaglabs.utils;

/**
 * Constantes globales del proyecto de automatización SwagLabs.
 */
public final class Constants {

    private Constants() { /* utilidad estática */ }

    // ── URLs ──────────────────────────────────────────────────────────────
    public static final String BASE_URL       = "https://www.saucedemo.com/";
    public static final String INVENTORY_PATH = "inventory.html";
    public static final String CART_PATH      = "cart.html";

    // ── Credenciales de prueba ────────────────────────────────────────────
    public static final String STANDARD_USER     = "standard_user";
    public static final String LOCKED_USER        = "locked_out_user";
    public static final String PROBLEM_USER       = "problem_user";
    public static final String PERFORMANCE_USER   = "performance_glitch_user";
    public static final String SAUCE_AUTH          = "secret_sauce";

    // ── Mensajes esperados ────────────────────────────────────────────────
    public static final String ORDER_CONFIRMATION = "THANK YOU FOR YOUR ORDER";
}
