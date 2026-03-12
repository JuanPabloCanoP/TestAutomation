package com.prueba.certification.swaglabs.utils;

/**
 * Helper con métodos de soporte para la automatización.
 */
public final class DriverUtils {

    private DriverUtils() { /* utilidad estática */ }

    /**
     * Genera el XPath de un botón dentro de una tarjeta de producto
     * identificada por el nombre visible del artículo.
     *
     * @param productName  Nombre exacto del producto tal como aparece en pantalla.
     * @param buttonClass  Clase CSS del botón (ej. "btn_primary", "cart_button").
     * @return XPath string listo para usar con By.xpath().
     */
    public static String productButtonXPath(String productName, String buttonClass) {
        return String.format(
                "//div[contains(@class,'inventory_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space(text())='%s']]" +
                "//button[contains(@class,'%s')]",
                productName, buttonClass
        );
    }
}
