package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement esperarVisible(By locator) {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(locator));
    }

    protected WebElement esperarClickable(By locator) {
        return wait.until(ExpectedConditions
                .elementToBeClickable(locator));
    }

    protected void escribir(By locator, String texto) {
        WebElement el = esperarVisible(locator);
        el.clear();
        el.sendKeys(texto);
    }

    protected void click(By locator) {
        esperarClickable(locator).click();
    }

    protected String obtenerTexto(By locator) {
        return esperarVisible(locator).getText();
    }

    protected boolean estaVisible(By locator) {
        try {
            return esperarVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}