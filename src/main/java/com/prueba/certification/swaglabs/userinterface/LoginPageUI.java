package com.prueba.certification.swaglabs.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Localizadores de la página de Login de SwagLabs.
 * URL: https://www.saucedemo.com/v1/
 */
public class LoginPageUI {

    public static final Target USERNAME = Target.the("campo de usuario")
            .located(By.id("user-name"));

    public static final Target PASSWORD = Target.the("campo de contraseña")
            .located(By.id("password"));

    public static final Target LOGIN_BUTTON = Target.the("botón de iniciar sesión")
            .located(By.id("login-button"));

    public static final Target ERROR_MESSAGE = Target.the("mensaje de error en login")
            .located(By.cssSelector("[data-test='error']"));
}
