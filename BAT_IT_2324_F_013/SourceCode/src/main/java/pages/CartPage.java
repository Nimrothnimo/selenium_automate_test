package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    By cartTitle = By.className("title");
    By productName = By.className("inventory_item_name");
    By productDescription = By.className("inventory_item_desc");
    By productPrice = By.className("inventory_item_price");
    By productQuantity = By.className("cart_quantity");
    By cartItems = By.className("cart_item");
    By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    By continueShoppingButton = By.id("continue-shopping");
    By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getCartTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartTitle)).getText();
    }

    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }

    public String getProductDescription() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productDescription)).getText();
    }

    public String getProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
    }

    public String getProductQuantity() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productQuantity)).getText();
    }

    public int getCartItemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTitle));
        return driver.findElements(cartItems).size();
    }

    public void removeBackpack() {
        wait.until(ExpectedConditions.elementToBeClickable(removeBackpackButton)).click();
        wait.until(ExpectedConditions.numberOfElementsToBe(cartItems, 0));
    }

    public boolean isCartEmpty() {
        wait.until(ExpectedConditions.numberOfElementsToBe(cartItems, 0));
        return driver.findElements(cartItems).isEmpty();
    }

    public void clickContinueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
    }
}
