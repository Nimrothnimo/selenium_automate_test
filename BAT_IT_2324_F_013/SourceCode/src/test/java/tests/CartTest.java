package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test(priority = 6)
    public void addOneProductToCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        Assert.assertEquals(productsPage.getCartBadgeText(), "1");

        productsPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartTitle(), "Your Cart");
        Assert.assertEquals(cartPage.getCartItemCount(), 1);
        Assert.assertEquals(cartPage.getProductName(), "Sauce Labs Backpack");

        System.out.println("TC006 Passed: Add One Product");
    }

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

        Assert.assertEquals(cartPage.getCartItemCount(), 2);

        System.out.println("TC007 Passed: Add Multiple Products");
    }

    @Test(priority = 8)
    public void removeProductFromCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeBackpack();

        Assert.assertTrue(cartPage.isCartEmpty());

        System.out.println("TC008 Passed: Remove Product");
    }

    @Test(priority = 9)
    public void verifyCartProductDetailsTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getProductName(), "Sauce Labs Backpack");
        Assert.assertTrue(cartPage.getProductDescription().contains("carry.allTheThings()"));
        Assert.assertEquals(cartPage.getProductPrice(), "$29.99");
        Assert.assertEquals(cartPage.getProductQuantity(), "1");

        System.out.println("TC009 Passed: Cart Product Details");
    }

    @Test(priority = 10)
    public void continueShoppingFromCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickContinueShopping();

        ProductsPage productsPageAfterBack = new ProductsPage(driver);

        Assert.assertEquals(productsPageAfterBack.getProductsTitle(), "Products");

        System.out.println("TC010 Passed: Continue Shopping");
    }
}
