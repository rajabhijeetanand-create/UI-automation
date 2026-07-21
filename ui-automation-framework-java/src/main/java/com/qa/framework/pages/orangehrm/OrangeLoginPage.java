package com.qa.framework.pages.orangehrm;

import com.qa.framework.core.ConfigReader;
import com.qa.framework.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for the OrangeHRM demo login page.
 */
public class OrangeLoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorAlert = By.cssSelector(".oxd-alert-content-text");

    public OrangeLoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginPage() {
        open(ConfigReader.get("orangehrm.base.url") + "/web/index.php/auth/login");
        waitForVisible(usernameInput);
    }

    public void login(String username, String password) {
        log.info("Logging in as '{}'", username);
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    public String getErrorAlertText() {
        return textOf(errorAlert);
    }
}
