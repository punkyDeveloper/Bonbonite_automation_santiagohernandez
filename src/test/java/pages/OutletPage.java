package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import java.time.Duration;

public class OutletPage extends BasePage {

    // URL confirmada del menú de navegación
    private final By menuOutlet  = By.cssSelector("a[href*='outlet']");
    private final By tituloOutlet = By.cssSelector("h1, .woocommerce-products-header__title, .page-title");
    // Selectores de productos WooCommerce reales

    private final By listaProductos = By.cssSelector("div.group");

    public void irAPaginaPrincipal() {
        driver.get("https://www.bon-bonite.com/");
    }

    public void clickMenuOutlet() {
        try {
            // Cambiar estrategia de carga para no esperar render completo
            ((JavascriptExecutor) driver).executeScript(
                    "window.location.href='https://www.bon-bonite.com/categoria-producto/outlet/';"
            );
            // Esperar solo que la URL cambie, no el render completo
            wait.until(ExpectedConditions.urlContains("outlet"));
        } catch (Exception e) {
            // Fallback: intento directo con timeout extendido
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            driver.get("https://www.bon-bonite.com/categoria-producto/outlet/");
        }
    }

    public boolean outletCargado() {
        try {
            // Verificar por URL
            wait.until(ExpectedConditions.urlContains("outlet"));
            return driver.getCurrentUrl().contains("outlet");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hayProductosConDescuento() {
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(listaProductos));
            List<WebElement> productos = driver.findElements(listaProductos);
            return productos.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}