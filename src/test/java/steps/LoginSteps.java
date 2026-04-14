package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.LoginPage;
import utils.DriverManager;

public class LoginSteps {

    private LoginPage loginPage;

    // Se ejecuta antes de cada escenario
    @Before
    public void setup() {
        DriverManager.getDriver();
        loginPage = new LoginPage();
    }

    // Se ejecuta después de cada escenario - cierra el navegador
    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("the user is on the login page")
    public void goToLoginPage() {
        loginPage.irAPaginaLogin();
    }

    @When("the user enters the email {string}")
    public void enterEmail(String cedula) {
        // El sitio usa cédula para iniciar sesión, no email
        loginPage.ingresarCedula(cedula);
    }

    // Ingresa la contraseña en el formulario de login
    @And("the user enters the login password {string}")
    public void enterLoginPassword(String password) {
        loginPage.ingresarPassword(password);
    }

    @And("the user clicks the login button")
    public void clickLoginButton() {
        loginPage.clickIniciarSesion();
    }

    // Verifica que el login fue exitoso
    @Then("the system authenticates the user successfully")
    public void verifySuccessfulLogin() {
        Assert.assertTrue("El login no fue exitoso",
                loginPage.loginExitoso());
    }

    @And("the user can see their active session")
    public void verifyActiveSession() {
        Assert.assertTrue("La sesión no está activa",
                loginPage.loginExitoso());
    }

    // Verifica que el sistema rechazó las credenciales incorrectas
    @Then("the system shows an invalid credentials error message")
    public void verifyInvalidCredentialsError() {
        Assert.assertTrue("Debería mostrar error de credenciales",
                loginPage.loginFallido());
    }

    @And("the user remains on the login page")
    public void verifyUserRemainsOnLoginPage() {
        Assert.assertTrue("El usuario no está en la página de login",
                loginPage.loginFallido());
    }
}