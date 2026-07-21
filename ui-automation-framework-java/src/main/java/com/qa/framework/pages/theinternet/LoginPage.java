package com.qa.framework.pages.theinternet;

import com.qa.framework.core.ConfigReader;
import com.qa.framework.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for https://the-internet.herokuapp.com/login
 */
public class LoginPage extends BasePage {

    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginPage() {
        open(ConfigReader.get("theinternet.base.url") + "/login");
    }

    public void login(String username, String password) {
        log.info("Logging in as '{}'", username);
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    public String getFlashMessage() {
        return textOf(flashMessage);
    }
}
