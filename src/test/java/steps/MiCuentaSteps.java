package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.LoginPage;
import pages.MiCuentaPage;
import utils.DriverManager;

public class MiCuentaSteps {

    private MiCuentaPage miCuentaPage;
    private LoginPage loginPage;

    @Before
    public void setup() {
        DriverManager.getDriver();
        miCuentaPage = new MiCuentaPage();
        loginPage = new LoginPage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("the user is logged into Bon-bonite")
    public void loginToBonBonite() {
        loginPage.irAPaginaLogin();
        loginPage.ingresarCedula("38791449");
        loginPage.ingresarPassword("Prueba1234!");
        loginPage.clickIniciarSesion();
    }

    @And("the user navigates to My Account section")
    public void navigateToMyAccount() {
        miCuentaPage.irAMiCuenta();
        // Hacer clic en "Actualizar Información" para activar los campos
        miCuentaPage.clickActualizarInformacion();
    }

    @When("the user changes their first name to {string}")
    public void changeFirstName(String nombre) {
        miCuentaPage.modificarNombre(nombre);
    }

    @And("the user changes their last name to {string}")
    public void changeLastName(String apellido) {
        miCuentaPage.modificarApellido(apellido);
    }

    @And("the user clicks the save changes button")
    public void clickSaveChanges() {
        miCuentaPage.clickGuardar();
    }

    @Then("the system confirms the changes were saved successfully")
    public void verifyChangesSaved() {
        Assert.assertTrue("Los cambios no fueron guardados correctamente",
                miCuentaPage.cambiosGuardadosExitosamente());
    }
}