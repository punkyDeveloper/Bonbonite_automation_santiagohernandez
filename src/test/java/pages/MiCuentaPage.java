package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MiCuentaPage extends BasePage {

    // URL correcta confirmada
    private final By btnActualizarInfo = By.cssSelector("button.update-info-btn");
    private final By campoNombre       = By.cssSelector("input[name='first_name']");
    private final By campoApellido     = By.cssSelector("input[name='last_name']");
    private final By btnGuardar        = By.cssSelector("button.save-info-btn");
    private final By mensajeExito      = By.id("profile-message");

    public void irAMiCuenta() {
        driver.get("https://www.bon-bonite.com/mi-cuenta/edit-account/");
    }

    public void clickActualizarInformacion() {
        // Primero hacer clic en "Actualizar Información" para mostrar los campos
        wait.until(ExpectedConditions.elementToBeClickable(btnActualizarInfo)).click();
        // Esperar a que aparezca el input de nombre
        wait.until(ExpectedConditions.visibilityOfElementLocated(campoNombre));
    }

    public void modificarNombre(String nombre) {
        WebElement campo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(campoNombre)
        );
        campo.clear();
        campo.sendKeys(nombre);
    }

    public void modificarApellido(String apellido) {
        WebElement campo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(campoApellido)
        );
        campo.clear();
        campo.sendKeys(apellido);
    }

    public void clickGuardar() {
        click(btnGuardar);
    }

    public boolean cambiosGuardadosExitosamente() {
        return estaVisible(mensajeExito);
    }
}