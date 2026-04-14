package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.OutletPage;
import utils.DriverManager;

public class OutletSteps {

    private OutletPage outletPage;

    @Before
    public void setup() {
        DriverManager.getDriver();
        outletPage = new OutletPage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("the user is on the Bon-bonite main page")
    public void goToMainPage() {
        outletPage.irAPaginaPrincipal();
    }

    @When("the user clicks on Outlet in the navigation menu")
    public void clickOutletMenu() {
        outletPage.clickMenuOutlet();
    }

    @Then("the system loads the Outlet module page")
    public void verifyOutletModuleLoaded() {
        Assert.assertTrue("El módulo Outlet no cargó correctamente",
                outletPage.outletCargado());
    }

    @And("the user can see products with discounted prices")
    public void verifyDiscountedProducts() {
        Assert.assertTrue("No se encontraron productos en Outlet",
                outletPage.hayProductosConDescuento());
    }
}