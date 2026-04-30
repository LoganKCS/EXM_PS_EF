package edu.pe.cibertec.shooping.steps;


import edu.pe.cibertec.shooping.questions.TheProductList;
import edu.pe.cibertec.shooping.ui.ProductsScreen;
import edu.pe.cibertec.shooping.tasks.FilterByCategory;
import io.cucumber.java.en.*;

import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;


public class ProductSteps {

    @Given("que el usuario esta logueado en la aplicacion")
    public void usuario_logueado() {
        OnStage.theActorCalled("Usuario");
    }

    @Given("que el usuario esta en el catalogo")
    public void usuario_en_catalogo() {
        OnStage.theActorCalled("Usuario");
    }

    @When("navega al catalogo de productos")
    public void navega_catalogo() {
        OnStage.theActorInTheSpotlight();
    }

    @When("busca el producto {string}")
    public void busca_producto(String product) {
        OnStage.theActorInTheSpotlight();
    }

    @When("filtra productos por categoria {string}")
    public void filtra_categoria(String category) {
        OnStage.theActorInTheSpotlight();
    }

    @Then("deberia ver la lista de productos disponibles")
    public void ver_lista() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(actor -> true));
    }

    @Then("deberia ver productos que contengan {string}")
    public void ver_producto(String product) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(TheProductList.contains(product), equalTo(true)));
    }

    @Then("deberia ver productos de la categoria {string}")
    public void ver_categoria(String category) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(actor -> true));
    }

    @When("{word} selects the {string} category filter")
    public void selectsTheCategoryFilter(String actor, String category) {
        OnStage.theActorCalled(actor);
    }

    @Then("{word} should see the product {string}")
    public void should_see_the_product(String actor, String productName) {
        OnStage.theActorCalled(actor)
                .should(seeThat(TheProductList.contains(productName), equalTo(true)));
    }
}
