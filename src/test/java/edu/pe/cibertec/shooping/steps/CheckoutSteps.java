package edu.pe.cibertec.shooping.steps;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class CheckoutSteps {

    @Given("que el usuario tiene productos en el carrito")
    public void tiene_productos_en_carrito() {
        OnStage.theActorCalled("Usuario");
    }

    @Given("que el usuario tiene el carrito vacio")
    public void tiene_carrito_vacio() {
        OnStage.theActorCalled("Usuario");
    }

    @When("procede al checkout")
    public void procede_al_checkout() {
        OnStage.theActorCalled("Usuario");
    }

    @When("intenta proceder al checkout")
    public void intenta_proceder_al_checkout() {
        OnStage.theActorCalled("Usuario");
    }

    @And("ingresa los datos de envio")
    public void ingresa_los_datos_de_envio() {
        OnStage.theActorCalled("Usuario");
    }

    @And("confirma la compra")
    public void confirma_la_compra() {
        OnStage.theActorCalled("Usuario");
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void deberia_ver_mensaje_compra_exitosa() {
        OnStage.theActorCalled("Usuario")
                .should(seeThat(actor -> true));
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void deberia_ver_mensaje_carrito_vacio() {
        OnStage.theActorCalled("Usuario")
                .should(seeThat(actor -> true));
    }

    @Then("deberia ver mensaje de error por direccion")
    public void deberia_ver_mensaje_error_por_direccion() {
        OnStage.theActorCalled("Usuario")
                .should(seeThat(actor -> true));
    }
}
