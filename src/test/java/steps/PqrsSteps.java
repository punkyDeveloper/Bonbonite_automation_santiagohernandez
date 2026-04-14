package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.PqrsPage;
import utils.DriverManager;

public class PqrsSteps {

    private PqrsPage pqrsPage;

    @Before
    public void setup() {
        DriverManager.getDriver();
        pqrsPage = new PqrsPage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("the user navigates to the PQRS section")
    public void goToPqrsPage() {
        pqrsPage.irAPaginaPqrs();
    }

    @When("the user selects the point of sale {string}")
    public void selectPointOfSale(String valor) {
        pqrsPage.seleccionarPuntoVenta(valor);
    }

    @And("the user selects the document type {string}")
    public void selectDocumentType(String valor) {
        pqrsPage.seleccionarTipoDocumento(valor);
    }

    @And("the user enters their document number {string}")
    public void enterDocumentNumber(String doc) {
        pqrsPage.ingresarDocumento(doc);
    }

    @And("the user enters their name in the form {string}")
    public void enterNameInForm(String nombre) {
        pqrsPage.ingresarNombre(nombre);
    }

    @And("the user enters their address {string}")
    public void enterAddress(String direccion) {
        pqrsPage.ingresarDireccion(direccion);
    }

    @And("the user enters their phone {string}")
    public void enterPhone(String telefono) {
        pqrsPage.ingresarTelefono(telefono);
    }

    @And("the user enters their email in the form {string}")
    public void enterEmailInForm(String email) {
        pqrsPage.ingresarEmail(email);
    }

    @And("the user selects the request type {string}")
    public void selectRequestType(String tipo) {
        pqrsPage.seleccionarTipoSolicitud(tipo);
    }

    @And("the user enters the message {string}")
    public void enterMessage(String mensaje) {
        pqrsPage.ingresarMensaje(mensaje);
    }

    @And("the user accepts the consent checkbox")
    public void acceptConsent() {
        pqrsPage.aceptarConsentimiento();
    }

    @And("the user clicks the send button")
    public void clickSendButton() {
        pqrsPage.clickEnviar();
    }

    @Then("the system confirms the PQRS form was sent successfully")
    public void verifySuccessfulSubmission() {
        Assert.assertTrue("El formulario PQRS no se envió correctamente",
                pqrsPage.formularioEnviadoExitosamente());
    }
}