package com.qa.framework.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.qa.framework.core.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * TestNG listener that feeds every test result into the Extent Spark report.
 * On failure it also attaches a screenshot taken from the active driver.
 */
public class ExtentTestNGListener implements ITestListener {

    private static final Logger LOG = LogManager.getLogger(ExtentTestNGListener.class);
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();
    private final ExtentReports extent = ExtentManager.getInstance();

    public static ExtentTest currentTest() {
        return CURRENT_TEST.get();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName(),
                result.getMethod().getDescription());
        CURRENT_TEST.set(test);
        LOG.info("STARTED: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        CURRENT_TEST.get().log(Status.PASS, "Test passed");
        LOG.info("PASSED: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = CURRENT_TEST.get();
        test.log(Status.FAIL, result.getThrowable());
        attachScreenshot(test, result.getMethod().getMethodName());
        LOG.error("FAILED: {}", result.getMethod().getMethodName(), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        CURRENT_TEST.get().log(Status.SKIP, "Test skipped");
        LOG.warn("SKIPPED: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        LOG.info("Extent Spark report written to reports/extent-spark-report.html");
    }

    private void attachScreenshot(ExtentTest test, String testName) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path dir = Path.of("reports", "screenshots");
            Files.createDirectories(dir);
            Path file = dir.resolve(testName + ".png");
            Files.copy(new java.io.ByteArrayInputStream(png), file, StandardCopyOption.REPLACE_EXISTING);
            test.addScreenCaptureFromPath("screenshots/" + file.getFileName());
        } catch (IllegalStateException | IOException e) {
            test.log(Status.WARNING, "Could not capture screenshot: " + e.getMessage());
            LOG.warn("Screenshot capture failed for {}: {}", testName, e.getMessage());
        }
    }
}
