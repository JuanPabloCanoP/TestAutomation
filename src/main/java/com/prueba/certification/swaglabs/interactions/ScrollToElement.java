package com.prueba.certification.swaglabs.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Scroll;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.By;

/**
 * Interaction de bajo nivel: hace scroll hasta un elemento identificado
 * por un selector CSS dado antes de interactuar con él.
 */
public class ScrollToElement implements Interaction {

    private final String cssSelector;

    public ScrollToElement(String cssSelector) {
        this.cssSelector = cssSelector;
    }

    @Override
    @Step("{0} hace scroll hasta el elemento '#cssSelector'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(net.serenitybdd.screenplay.targets.Target
                        .the("elemento destino")
                        .located(By.cssSelector(cssSelector)))
        );
    }

    public static ScrollToElement withCss(String cssSelector) {
        return Tasks.instrumented(ScrollToElement.class, cssSelector);
    }
}
