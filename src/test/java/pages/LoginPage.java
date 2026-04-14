package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // ── Locators reales del sitio bon-bonite.com ──────────────────────────────
    // El campo de login usa CÉDULA, no email
    private final By campoCedula    = By.id("username");
    private final By campoPassword  = By.id("password");
    private final By btnLogin       = By.cssSelector("button[name='login']");

    private final By linkMiCuenta   = By.cssSelector("a[href*='mi-cuenta']");
    private final By mensajeError = By.cssSelector(".woocommerce-error li");
    // ── Métodos ───────────────────────────────────────────────────────────────
    public void irAPaginaLogin() {
        driver.get("https://www.bon-bonite.com/mi-cuenta/");
    }

    // El sitio usa número de cédula para iniciar sesión
    public void ingresarCedula(String cedula) {
        escribir(campoCedula, cedula);
    }

    public void ingresarPassword(String password) {
        escribir(campoPassword, password);
    }

    public void clickIniciarSesion() {
        click(btnLogin);
    }

    public boolean loginExitoso() {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("mi-cuenta"),
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".woocommerce-MyAccount-content"))
            ));
            return !driver.getCurrentUrl().contains("login");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean loginFallido() {
        return estaVisible(mensajeError);
    }
}