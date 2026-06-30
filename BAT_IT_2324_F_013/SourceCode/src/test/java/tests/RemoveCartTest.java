package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class RemoveCartTest extends BaseTest {

    @Test(priority = 8)
    public void removeProductFromCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        Assert.assertEquals(productsPage.getCartBadgeText(), "1");

        productsPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartTitle(), "Your Cart");

        cartPage.removeBackpack();

        Assert.assertTrue(cartPage.isCartEmpty());

        System.out.println("TC008 Passed: Product Removed Successfully");
    }
}
