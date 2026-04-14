package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PqrsPage extends BasePage {

    // Selectores por coincidencia parcial de ID (el sufijo UID es dinámico)
    private final By campoNombre    = By.cssSelector("[id*='forminator-field-name-1_']");
    private final By campoDireccion = By.cssSelector("[id*='forminator-field-address-1-street_address_']");
    private final By campoDocumento = By.cssSelector("[id*='forminator-field-text-1_']");
    private final By campoTelefono  = By.cssSelector("[id*='forminator-field-phone-1_']");
    private final By campoEmail     = By.cssSelector("[id*='forminator-field-email-1_']");
    private final By campoMensaje   = By.cssSelector("[id*='forminator-field-textarea-1_']");
    private final By checkConsent   = By.cssSelector("[id*='forminator-field-consent-1_']");
    private final By botonEnviar    = By.cssSelector("button.forminator-button-submit");

    // Selects nativos (ocultos, interacción via JS)
    private final By selectPuntoVenta    = By.cssSelector("[id*='__field--select-1_']");
    private final By selectTipoDocumento = By.cssSelector("[id*='__field--select-2_']");
    private final By selectTipo          = By.cssSelector("[id*='__field--select-3_']");

    public void irAPaginaPqrs() {
        driver.get("https://www.bon-bonite.com/pqrs/");
        // Esperar que el formulario esté presente en el DOM (no visible, ya que Forminator lo renderiza dinámicamente)
        wait.until(ExpectedConditions.presenceOfElementLocated(campoNombre));
        // Scroll al formulario para asegurarse que esté en viewport
        WebElement campo = driver.findElement(campoNombre);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", campo);
    }

    private void seleccionarSelect2(By selectNativo, String valor) {
        WebElement select = wait.until(ExpectedConditions.presenceOfElementLocated(selectNativo));
        ((JavascriptExecutor) driver).executeScript(
                "var s = arguments[0];" +
                        "s.value = arguments[1];" +
                        "s.dispatchEvent(new Event('change', { bubbles: true }));",
                select, valor
        );
    }

    public void seleccionarPuntoVenta(String valor) {
        seleccionarSelect2(selectPuntoVenta, valor);
    }

    public void seleccionarTipoDocumento(String valor) {
        seleccionarSelect2(selectTipoDocumento, valor);
    }

    public void seleccionarTipoSolicitud(String valor) {
        seleccionarSelect2(selectTipo, valor);
    }

    private void llenarCampo(By locator, String texto) {
        WebElement campo = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", campo, texto);
        campo.sendKeys(" "); // Dispara eventos de validación
        campo.clear();
        campo.sendKeys(texto);
    }

    public void ingresarDocumento(String doc)       { llenarCampo(campoDocumento, doc); }
    public void ingresarNombre(String nombre)       { llenarCampo(campoNombre, nombre); }
    public void ingresarDireccion(String direccion) { llenarCampo(campoDireccion, direccion); }
    public void ingresarTelefono(String telefono)   { llenarCampo(campoTelefono, telefono); }
    public void ingresarEmail(String email)         { llenarCampo(campoEmail, email); }
    public void ingresarMensaje(String mensaje)     { llenarCampo(campoMensaje, mensaje); }

    public void aceptarConsentimiento() {
        WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(checkConsent));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }

    public void clickEnviar() {
        wait.until(ExpectedConditions.elementToBeClickable(botonEnviar)).click();
    }

    public boolean formularioEnviadoExitosamente() {
        try {
            By mensajeExito = By.cssSelector(".forminator-response-message.forminator-success");
            wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeExito));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}