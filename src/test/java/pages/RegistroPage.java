package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegistroPage extends BasePage {

    // ── Locators reales del sitio bon-bonite.com ──────────────────────────────
    private final By btnMostrarRegistro = By.id("show_register");
    private final By campoCedula        = By.id("reg_username");
    private final By campoNombre        = By.id("first_name");
    private final By campoApellido      = By.id("last_name");
    private final By campoEmail         = By.id("reg_email");
    private final By campoPassword      = By.id("reg_password");
    private final By campoConfirm       = By.id("reg_password2");
    private final By checkPrivacidad    = By.id("privacy_policy_reg");
    private final By btnRegistrar       = By.cssSelector("button[name='register']");
    private final By mensajeExito       = By.cssSelector(".woocommerce-message");

    // ── Métodos ───────────────────────────────────────────────────────────────
    public void irAPaginaRegistro() {
        driver.get("https://www.bon-bonite.com/mi-cuenta/");
    }

    public void clickMostrarFormularioRegistro() {
        // Hace clic en "Regístrate" para mostrar el formulario oculto
        wait.until(ExpectedConditions.elementToBeClickable(btnMostrarRegistro)).click();
        // Espera a que el formulario sea visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(campoCedula));
    }

    public void ingresarCedulaUnica() {
        // Genera una cédula única usando timestamp para evitar duplicados
        String cedulaUnica = String.valueOf(System.currentTimeMillis()).substring(5);
        escribir(campoCedula, cedulaUnica);
    }

    public void ingresarNombre(String nombre) {
        escribir(campoNombre, nombre);
    }

    public void ingresarApellido(String apellido) {
        escribir(campoApellido, apellido);
    }

    public void ingresarEmailUnico() {
        String emailUnico = "santiago.h" + System.currentTimeMillis() + "@test.com";
        escribir(campoEmail, emailUnico);
    }

    public void ingresarPassword(String password) {
        escribir(campoPassword, password);
        escribir(campoConfirm, password);
    }

    public void aceptarPoliticaDatos() {
        // Usar JavaScript porque el checkbox puede estar bloqueado por CSS
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "document.getElementById('privacy_policy_reg').click();"
        );
    }

    public void clickRegistrar() {
        click(btnRegistrar);
    }

    public boolean registroExitoso() {
        try {
            // Verifica que aparece el saludo "Hola, [nombre]" después del registro
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("h3")
            ));
            return driver.findElement(By.cssSelector("h3"))
                    .getText().contains("Hola");
        } catch (Exception e) {
            return false;
        }
    }
}