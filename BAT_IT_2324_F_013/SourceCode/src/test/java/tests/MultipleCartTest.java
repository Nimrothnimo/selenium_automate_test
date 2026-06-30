package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class MultipleCartTest extends BaseTest {

    @Test(priority = 7)
    public void addMultipleProductsToCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addBackpackToCart();
        productsPage.addBikeLightToCart();

        Assert.assertEquals(productsPage.getCartBadgeText(), "2");

        productsPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartTitle(), "Your Cart");
        Assert.assertEquals(cartPage.getCartItemCount(), 2);

        System.out.println("TC007 Passed: Multiple Products Added to Cart Successfully");
    }
}
