package com.qa.framework.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Creates and holds one WebDriver per thread.
 * Selenium Manager (built into Selenium 4.6+) downloads the matching
 * chromedriver automatically, so no manual driver setup is needed.
 */
public final class DriverFactory {

    private static final Logger LOG = LogManager.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("Driver not started. Call initDriver() first.");
        }
        return driver;
    }

    public static void initDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,900");
        options.addArguments("--disable-gpu", "--no-sandbox", "--disable-dev-shm-usage");
        if (ConfigReader.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait.seconds")));
        DRIVER.set(driver);
        LOG.info("Chrome started (headless={})", ConfigReader.getBoolean("headless"));
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
            LOG.info("Chrome closed");
        }
    }
}
