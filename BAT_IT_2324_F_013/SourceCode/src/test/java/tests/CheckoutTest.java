package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    private CheckoutPage openCheckoutPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-one.html"),
                "Checkout step one page was not opened. Current URL: " + driver.getCurrentUrl()
        );

        return new CheckoutPage(driver);
    }

    @Test(priority = 11)
    public void checkoutWithValidDetailsTest() {
        CheckoutPage checkoutPage = openCheckoutPage();

        checkoutPage.enterCheckoutInfo("Nimo", "Tester", "30000");

        Assert.assertTrue(
                checkoutPage.isOnOverviewPage(),
                "Checkout overview page was not opened. Current URL: " + driver.getCurrentUrl()
        );


        System.out.println("TC011 Passed: Checkout With Valid Details");
    }

    @Test(priority = 12)
    public void checkoutEmptyFirstNameTest() {
        CheckoutPage checkoutPage = openCheckoutPage();

        checkoutPage.enterCheckoutInfo("", "Tester", "30000");

        Assert.assertTrue(
                checkoutPage.getErrorMessage().contains("First Name is required"),
                "First name validation message was not displayed"
        );

        System.out.println("TC012 Passed: Empty First Name");
    }

    @Test(priority = 13)
    public void checkoutEmptyLastNameTest() {
        CheckoutPage checkoutPage = openCheckoutPage();

        checkoutPage.enterCheckoutInfo("Nimo", "", "30000");

        Assert.assertTrue(
                checkoutPage.getErrorMessage().contains("Last Name is required"),
                "Last name validation message was not displayed"
        );

        System.out.println("TC013 Passed: Empty Last Name");
    }

    @Test(priority = 14)
    public void checkoutEmptyPostalCodeTest() {
        CheckoutPage checkoutPage = openCheckoutPage();

        checkoutPage.enterCheckoutInfo("Nimo", "Tester", "");

        Assert.assertTrue(
                checkoutPage.getErrorMessage().contains("Postal Code is required"),
                "Postal code validation message was not displayed"
        );

        System.out.println("TC014 Passed: Empty Postal Code");
    }

    @Test(priority = 15)
    public void completeOrderSuccessfullyTest() {
        CheckoutPage checkoutPage = openCheckoutPage();

        checkoutPage.enterCheckoutInfo("Nimo", "Tester", "30000");


        Assert.assertTrue(
                checkoutPage.isOnOverviewPage(),
                "Checkout overview page was not opened before finishing order. Current URL: " + driver.getCurrentUrl()
        );

        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getCompleteMessage(),
                "Thank you for your order!",
                "Order complete message is wrong"
        );

        System.out.println("TC015 Passed: Complete Order Successfully");
    }
}