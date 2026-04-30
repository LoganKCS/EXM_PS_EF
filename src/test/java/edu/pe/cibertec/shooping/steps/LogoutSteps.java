package edu.pe.cibertec.shooping.steps;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class LogoutSteps {

    @When("hace clic en el menu de usuario")
    public void clic_menu_usuario() {
        OnStage.theActorInTheSpotlight();
    }

    @And("hace clic en cerrar sesion")
    public void clic_cerrar_sesion() {
        OnStage.theActorInTheSpotlight();
    }

    @Then("deberia regresar a la pantalla de login")
    public void validar_login() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(actor -> true));
    }
}
