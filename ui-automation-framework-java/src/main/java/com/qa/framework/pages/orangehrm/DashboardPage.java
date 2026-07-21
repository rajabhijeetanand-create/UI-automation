package com.qa.framework.pages.orangehrm;

import com.qa.framework.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page object for the OrangeHRM dashboard.
 * Also exposes the sidebar menu search used by the search test.
 */
public class DashboardPage extends BasePage {

    private final By headerTitle = By.cssSelector(".oxd-topbar-header-breadcrumb h6");
    private final By sidebarSearchInput = By.cssSelector(".oxd-main-menu-search input");
    private final By sidebarMenuItems = By.cssSelector(".oxd-main-menu-item--name");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderTitle() {
        return textOf(headerTitle);
    }

    public void searchMenu(String term) {
        log.info("Searching sidebar menu for '{}'", term);
        type(sidebarSearchInput, term);
    }

    public List<String> getVisibleMenuItems() {
        wait.until(ExpectedConditions.numberOfElementsToBe(sidebarMenuItems, 1));
        return driver.findElements(sidebarMenuItems).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .collect(Collectors.toList());
    }
}
