package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.RegistroPage;
import utils.DriverManager;

public class RegistroSteps {

    private RegistroPage registroPage;

    @Before
    public void setup() {
        DriverManager.getDriver();
        registroPage = new RegistroPage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("the user is on the Bon-bonite registration page")
    public void goToRegistrationPage() {
        registroPage.irAPaginaRegistro();
    }

    @When("the user clicks the show register button")
    public void clickShowRegisterButton() {
        // Hace clic en el span "Regístrate" para mostrar el formulario
        registroPage.clickMostrarFormularioRegistro();
    }

    // Genera cédula única para evitar duplicados
    @And("the user enters a unique cedula number")
    public void enterUniqueCedula() {
        registroPage.ingresarCedulaUnica();
    }

    @And("the user enters their first name {string}")
    public void enterFirstName(String nombre) {
        registroPage.ingresarNombre(nombre);
    }

    @And("the user enters their last name {string}")
    public void enterLastName(String apellido) {
        registroPage.ingresarApellido(apellido);
    }

    // Genera email único para evitar duplicados
    @And("the user enters a valid unique email")
    public void enterUniqueEmail() {
        registroPage.ingresarEmailUnico();
    }

    @And("the user enters the registration password {string}")
    public void enterRegistrationPassword(String password) {
        registroPage.ingresarPassword(password);
    }

    @And("the user accepts the data policy")
    public void acceptDataPolicy() {
        registroPage.aceptarPoliticaDatos();
    }

    @And("the user submits the registration form")
    public void submitRegistrationForm() {
        registroPage.clickRegistrar();
    }

    @Then("the system shows a successful registration message")
    public void verifySuccessfulRegistration() {
        Assert.assertTrue("El registro no fue exitoso",
                registroPage.registroExitoso());
    }
}