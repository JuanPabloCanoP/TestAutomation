package com.prueba.certification.swaglabs.tasks;

import com.prueba.certification.swaglabs.userinterface.LoginPageUI;
import com.prueba.certification.swaglabs.utils.Constants;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.annotations.Step;

/**
 * Task: Abre el sitio SwagLabs e inicia sesión con las credenciales dadas.
 */
public class Login implements Task {

    private final String username;
    private final String password;

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    @Step("{0} inicia sesión en SwagLabs con el usuario '#username'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(Constants.BASE_URL),
                Enter.theValue(username).into(LoginPageUI.USERNAME),
                Enter.theValue(password).into(LoginPageUI.PASSWORD),
                Click.on(LoginPageUI.LOGIN_BUTTON)
        );
    }

    /** Usa la contraseña por defecto de SauceDemo. */
    public static Login as(String username) {
        return Tasks.instrumented(Login.class, username, Constants.SAUCE_AUTH);
    }
}
