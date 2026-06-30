package utilities;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementHelper {

    private WebDriver driver;
    private WebDriverWait wait;

    public ElementHelper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void slowDown() {
        try {
            Thread.sleep(1000); // Change to 1500 or 2000 if you want slower
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public WebElement highlight(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
                    "arguments[0].scrollIntoView({block:'center'});" +
                    "arguments[0].style.border='4px solid red';" +
                    "arguments[0].style.background='yellow';" +
                    "arguments[0].style.transition='all 0.3s';",
                    element
            );
        } catch (Exception ignored) {
        }

        slowDown();
        return element;
    }

    public void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        highlight(locator);

        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }

        slowDown();
    }

    public void type(By locator, String text) {
        WebElement element = highlight(locator);
        element.clear();
        element.sendKeys(text);
        slowDown();
    }

    public String getText(By locator) {
        return highlight(locator).getText();
    }

    public int getElementCount(By locator) {
        slowDown();
        return driver.findElements(locator).size();
    }

    public boolean isElementNotPresent(By locator) {
        slowDown();
        return driver.findElements(locator).isEmpty();
    }

    public void waitForUrlContains(String text) {
        wait.until(ExpectedConditions.urlContains(text));
        slowDown();
    }

    public void waitForUrlToBe(String url) {
        wait.until(ExpectedConditions.urlToBe(url));
        slowDown();
    }

    public void waitForElementCount(By locator, int count) {
        wait.until(ExpectedConditions.numberOfElementsToBe(locator, count));
        slowDown();
    }
}
