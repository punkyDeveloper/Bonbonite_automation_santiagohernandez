package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import org.openqa.selenium.WebElement;

public class ZapatosPage extends BasePage {


    private final By listaProductos = By.cssSelector("div.group");
    private final By nombreProducto = By.cssSelector("h4.product-title");
    private final By precioProducto = By.cssSelector("span.product-price");

    public void irAPaginaPrincipal() {
        driver.get("https://www.bon-bonite.com/");
    }

    public void clickMenuZapatos() {
        driver.get("https://www.bon-bonite.com/categoria-producto/zapatos-mujer/");
    }

    public boolean zapatosCargado() {
        try {
            wait.until(ExpectedConditions.urlContains("zapatos"));
            return driver.getCurrentUrl().contains("zapatos");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hayProductos() {
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(listaProductos));
            return driver.findElements(listaProductos).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean productosConNombreYPrecio() {
        try {
            List<WebElement> nombres = driver.findElements(nombreProducto);
            List<WebElement> precios = driver.findElements(precioProducto);
            return nombres.size() > 0 && precios.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}