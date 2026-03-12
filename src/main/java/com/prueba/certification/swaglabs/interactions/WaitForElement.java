package com.prueba.certification.swaglabs.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Interaction de bajo nivel: espera explícita hasta que un elemento CSS
 * sea visible en pantalla. Útil para páginas con carga dinámica.
 */
public class WaitForElement implements Interaction {

    private final String cssSelector;

    public WaitForElement(String cssSelector) {
        this.cssSelector = cssSelector;
    }

    @Override
    @Step("{0} espera a que el elemento '#cssSelector' sea visible")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(
                        net.serenitybdd.screenplay.targets.Target
                                .the("elemento esperado")
                                .located(By.cssSelector(cssSelector)),
                        isVisible()
                ).forNoMoreThan(10).seconds()
        );
    }

    public static WaitForElement withCss(String cssSelector) {
        return Tasks.instrumented(WaitForElement.class, cssSelector);
    }
}
