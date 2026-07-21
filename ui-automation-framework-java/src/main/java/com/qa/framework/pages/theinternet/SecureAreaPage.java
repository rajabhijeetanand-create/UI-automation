package com.qa.framework.pages.theinternet;

import com.qa.framework.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for the secure area shown after a successful login
 * (https://the-internet.herokuapp.com/secure).
 */
public class SecureAreaPage extends BasePage {

    private final By heading = By.tagName("h2");
    private final By logoutButton = By.cssSelector("a.button");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return textOf(heading);
    }

    public void logout() {
        log.info("Logging out");
        click(logoutButton);
    }
}
