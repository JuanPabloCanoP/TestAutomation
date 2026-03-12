package com.prueba.certification.swaglabs.stepdefinitions;

import com.prueba.certification.swaglabs.questions.ItemDescription;
import com.prueba.certification.swaglabs.questions.ItemPrice;
import com.prueba.certification.swaglabs.questions.PurchaseConfirmation;
import com.prueba.certification.swaglabs.tasks.AddItemToCart;
import com.prueba.certification.swaglabs.tasks.CompleteCheckout;
import com.prueba.certification.swaglabs.tasks.Login;
import com.prueba.certification.swaglabs.tasks.NavigateToCart;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;


import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ShoppingStepDefinitions {

    @Before
    public void prepararEscenario() {
        WebDriverManager.chromedriver().setup();
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el usuario {string} inicia sesión en SwagLabs")
    public void elUsuarioIniciaSecion(String username) {
        OnStage.theActorCalled("Cliente").wasAbleTo(
                Login.as(username)
        );
    }

    @Cuando("el usuario agrega {string} al carrito")
    public void agregarArticuloAlCarrito(String nombreArticulo) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddItemToCart.named(nombreArticulo)
        );
    }

    @Cuando("el usuario agrega los siguientes artículos al carrito:")
    public void agregarMultiplesArticulosAlCarrito(DataTable dataTable) {
        List<String> articulos = dataTable.asList();
        articulos.forEach(articulo ->
                OnStage.theActorInTheSpotlight().attemptsTo(AddItemToCart.named(articulo))
        );
    }

    @Y("el usuario navega al carrito de compras")
    public void navegarAlCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                NavigateToCart.now()
        );
    }

    @Y("el usuario completa el checkout con nombre {string} apellido {string} y código postal {string}")
    public void completarCheckout(String nombre, String apellido, String codigoPostal) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompleteCheckout.withDetails(nombre, apellido, codigoPostal)
        );
    }

    @Entonces("la compra debe completarse exitosamente")
    public void verificarCompraExitosa() {
        boolean resultado = PurchaseConfirmation.status()
                .answeredBy(OnStage.theActorInTheSpotlight());
        assertThat(resultado)
                .as("Debe mostrar: 'THANK YOU FOR YOUR ORDER'")
                .isTrue();
    }

    @Cuando("el precio de {string} debe ser {string}")
    public void verificarPrecioArticulo(String nombreArticulo, String precioEsperado) {
        String precio = ItemPrice.of(nombreArticulo)
                .answeredBy(OnStage.theActorInTheSpotlight());
        assertThat(precio)
                .as("El precio de " + nombreArticulo + " debe ser " + precioEsperado)
                .isEqualTo(precioEsperado);
    }

    @Entonces("la descripción de {string} debe contener {string}")
    public void verificarDescripcionArticulo(String nombreArticulo, String textoEsperado) {
        String descripcion = ItemDescription.of(nombreArticulo)
                .answeredBy(OnStage.theActorInTheSpotlight());
        assertThat(descripcion)
                .as("La descripción de " + nombreArticulo + " debe contener: " + textoEsperado)
                .contains(textoEsperado);
    }
}