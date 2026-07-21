package com.qa.tests.search;

import com.qa.framework.core.ConfigReader;
import com.qa.framework.pages.orangehrm.DashboardPage;
import com.qa.framework.pages.orangehrm.OrangeLoginPage;
import com.qa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Login and search workflow tests against the OrangeHRM public demo.
 * The demo is a shared instance, so testng.xml runs this class sequentially.
 */
public class SearchTests extends BaseTest {

    @Test(description = "Login with valid credentials lands on the dashboard")
    public void validLoginLandsOnDashboard() {
        OrangeLoginPage loginPage = new OrangeLoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);

        loginPage.openLoginPage();
        loginPage.login(ConfigReader.get("orangehrm.valid.username"),
                ConfigReader.get("orangehrm.valid.password"));

        waitForUrlContains("/dashboard");
        Assert.assertEquals(dashboard.getHeaderTitle(), "Dashboard",
                "Dashboard header should be shown after a valid login");
    }

    @Test(description = "Login with invalid credentials shows an error alert")
    public void invalidLoginShowsErrorAlert() {
        OrangeLoginPage loginPage = new OrangeLoginPage(driver);

        loginPage.openLoginPage();
        loginPage.login("WrongUser", "WrongPass123");

        Assert.assertEquals(loginPage.getErrorAlertText(), "Invalid credentials",
                "Invalid credentials alert should be shown");
    }

    @Test(description = "Sidebar search filters menu items and shows a result")
    public void sidebarSearchFiltersMenu() {
        OrangeLoginPage loginPage = new OrangeLoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);

        loginPage.openLoginPage();
        loginPage.login(ConfigReader.get("orangehrm.valid.username"),
                ConfigReader.get("orangehrm.valid.password"));
        waitForUrlContains("/dashboard");

        dashboard.searchMenu("Admin");

        List<String> results = dashboard.getVisibleMenuItems();
        Assert.assertEquals(results.size(), 1, "Exactly one menu item should match");
        Assert.assertEquals(results.get(0), "Admin", "The matching menu item should be 'Admin'");
    }
}
