package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertEquals(loginPage.getProductsTitle(), "Products");
        System.out.println("TC001 Passed: Valid Login");
    }

    @Test(priority = 2)
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong_user", "wrong_password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));
        System.out.println("TC002 Passed: Invalid Login");
    }

    @Test(priority = 3)
    public void lockedOutUserLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Sorry, this user has been locked out"));
        System.out.println("TC003 Passed: Locked User");
    }

    @Test(priority = 4)
    public void logoutTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        loginPage.logout();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        System.out.println("TC004 Passed: Logout");
    }
}
