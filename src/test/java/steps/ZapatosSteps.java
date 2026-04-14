package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.ZapatosPage;
import utils.DriverManager;

public class ZapatosSteps {

    private ZapatosPage zapatosPage;

    @Before
    public void setup() {
        DriverManager.getDriver();
        zapatosPage = new ZapatosPage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("the user is on the Bon-bonite home page")
    public void goToHomePage() {
        zapatosPage.irAPaginaPrincipal();
    }

    @When("the user clicks on Zapatos in the navigation menu")
    public void clickZapatosMenu() {
        zapatosPage.clickMenuZapatos();
    }

    @Then("the system loads the Shoes module page")
    public void verifyShopModuleLoaded() {
        Assert.assertTrue("El módulo Zapatos no cargó correctamente",
                zapatosPage.zapatosCargado());
    }

    @And("the user can see a list of products with images")
    public void verifyProductList() {
        Assert.assertTrue("No se encontraron productos en Zapatos",
                zapatosPage.hayProductos());
    }

    @And("each product shows its name and price clearly")
    public void verifyProductNameAndPrice() {
        Assert.assertTrue("Los productos no muestran nombre y precio",
                zapatosPage.productosConNombreYPrecio());
    }
}