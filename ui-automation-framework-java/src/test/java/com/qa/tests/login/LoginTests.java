package com.qa.tests.login;

import com.qa.framework.core.ConfigReader;
import com.qa.framework.pages.theinternet.LoginPage;
import com.qa.framework.pages.theinternet.SecureAreaPage;
import com.qa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login workflow tests against https://the-internet.herokuapp.com/login
 */
public class LoginTests extends BaseTest {

    @Test(description = "Login with valid credentials lands on the secure area")
    public void validLoginLandsOnSecureArea() {
        LoginPage loginPage = new LoginPage(driver);
        SecureAreaPage securePage = new SecureAreaPage(driver);

        loginPage.openLoginPage();
        loginPage.login(ConfigReader.get("theinternet.valid.username"),
                ConfigReader.get("theinternet.valid.password"));

        waitForUrlContains("/secure");
        Assert.assertEquals(securePage.getHeading(), "Secure Area",
                "Secure area heading should be shown after a valid login");
        Assert.assertTrue(loginPage.getFlashMessage().contains("You logged into a secure area!"),
                "Success flash message should be shown");
    }

    @Test(description = "Login with invalid credentials shows an error message")
    public void invalidLoginShowsError() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();
        loginPage.login("wronguser", "wrongpassword");

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "User should stay on the login page");
        Assert.assertTrue(loginPage.getFlashMessage().contains("Your username is invalid!"),
                "Error flash message should be shown");
    }

    @Test(description = "User can log out after logging in")
    public void userCanLogOut() {
        LoginPage loginPage = new LoginPage(driver);
        SecureAreaPage securePage = new SecureAreaPage(driver);

        loginPage.openLoginPage();
        loginPage.login(ConfigReader.get("theinternet.valid.username"),
                ConfigReader.get("theinternet.valid.password"));
        waitForUrlContains("/secure");

        securePage.logout();

        waitForUrlContains("/login");
        Assert.assertTrue(loginPage.getFlashMessage().contains("You logged out of the secure area!"),
                "Logout flash message should be shown");
    }
}
//end