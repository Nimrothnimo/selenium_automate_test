package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartDetailsTest extends BaseTest {

    @Test(priority = 9)
    public void verifyCartProductDetailsTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartTitle(), "Your Cart");
        Assert.assertEquals(cartPage.getProductName(), "Sauce Labs Backpack");
        Assert.assertTrue(cartPage.getProductDescription().contains("carry.allTheThings()"));
        Assert.assertEquals(cartPage.getProductPrice(), "$29.99");
        Assert.assertEquals(cartPage.getProductQuantity(), "1");

        System.out.println("TC009 Passed: Cart Product Details Verified");
    }
}
