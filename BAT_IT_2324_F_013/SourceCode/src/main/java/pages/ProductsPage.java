package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    By productsTitle = By.className("title");
    By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    By addBikeLightButton = By.id("add-to-cart-sauce-labs-bike-light");
    By cartIcon = By.className("shopping_cart_link");
    By cartBadge = By.className("shopping_cart_badge");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getProductsTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productsTitle)).getText();
    }

    public String getCurrentUrl() {
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        return driver.getCurrentUrl();
    }

    public void addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addBackpackButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
    }

    public void addBikeLightToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addBikeLightButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
    }

    public String getCartBadgeText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));
    }
}
