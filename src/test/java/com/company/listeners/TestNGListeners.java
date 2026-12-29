package com.company.listeners;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.company.base.BaseTest;
import com.company.utilities.ExtentManager;
import com.company.utilities.Log;

public class TestNGListeners implements ITestListener, ISuiteListener {

    private ExtentReports extent;

    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    private static final Logger logger = Log.getLogger();


    // Initialize Extent Report
    @Override
    public void onStart(ISuite suite) {

        extent = ExtentManager.getInstance();

        logger.info("Test Suite Started: " + suite.getName());

        logger.info("Extent Report initialized successfully");

    }


    // Create Extent Test Entry
    @Override
    public void onTestStart(ITestResult result) {

        String browser = result.getTestContext()
                               .getCurrentXmlTest()
                               .getParameter("browser");

        if (browser == null) {
            browser = "Unknown";
        }

        String testName = result.getMethod().getMethodName();

        String description = result.getMethod().getDescription();

        ExtentTest test = extent.createTest(testName, description);

        test.assignDevice(browser);

        extentTest.set(test);

        extentTest.get().log(Status.INFO, "Browser: " + browser);

        extentTest.get().log(Status.INFO, "Test Execution Started");

        logger.info("TEST STARTED: " + testName + " | Browser: " + browser);

    }


    // Log Successful Test
    @Override
    public void onTestSuccess(ITestResult result) {

        long executionTime = result.getEndMillis() - result.getStartMillis();

        if (extentTest.get() != null) {

            extentTest.get().log(Status.PASS, "Test Passed Successfully");

            extentTest.get().info(
                    "Execution Time: " + (executionTime / 1000.0) + " seconds"
            );

        }

        logger.info(
                "TEST PASSED: " + result.getMethod().getMethodName()
                + " | Execution Time: " + (executionTime / 1000.0) + " seconds"
        );

        extentTest.remove();

    }


    // Log Failed Test
    @Override
    public void onTestFailure(ITestResult result) {

        long executionTime = result.getEndMillis() - result.getStartMillis();

        boolean willRetry = Boolean.TRUE.equals(result.getAttribute("retry"));

        if (extentTest.get() != null) {

            if (willRetry) {

                logger.warn(
                        "TEST FAILED - RETRY REQUESTED: " + result.getName()
                );

                extentTest.get().log(
                        Status.WARNING,
                        "Test failed. Another execution will be attempted."
                );

            } else {

                logger.error(
                        "TEST FAILED - NO MORE RETRIES: " + result.getName(),
                        result.getThrowable()
                );

                extentTest.get().log(
                        Status.FAIL,
                        "Test failed after all retry attempts."
                );

                if (result.getThrowable() != null) {

                    extentTest.get().fail(result.getThrowable());

                }

                captureScreenshot(result);

            }

            extentTest.get().info(
                    "Execution Time: " + (executionTime / 1000.0) + " seconds"
            );

        } else if (!willRetry) {

            captureScreenshot(result);

        }

        extentTest.remove();

    }


    // Log Skipped Test
    @Override
    public void onTestSkipped(ITestResult result) {

        if (extentTest.get() != null) {

            extentTest.get().log(Status.SKIP, "Test Skipped");

            if (result.getThrowable() != null) {

                extentTest.get().skip(result.getThrowable());

            }

        }

        logger.warn(
                "TEST SKIPPED: " + result.getMethod().getMethodName(),
                result.getThrowable()
        );

        extentTest.remove();

    }


    // Capture Failure Screenshot
    private void captureScreenshot(ITestResult result) {

        Object testClass = result.getInstance();

        if (!(testClass instanceof BaseTest)) {

            logger.warn("Unable to access BaseTest instance. Screenshot not captured.");

            return;

        }

        BaseTest baseTest = (BaseTest) testClass;

        WebDriver driver = baseTest.getDriver();

        if (driver == null) {

            logger.warn("WebDriver is null. Screenshot not captured.");

            return;

        }

        try {

            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);


            // Create screenshots directory
            Path screenshotDirectory = Paths.get(
                    System.getProperty("user.dir"),
                    "screenshots"
            );

            Files.createDirectories(screenshotDirectory);


            // Generate unique filename
            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            String fileName = result.getMethod().getMethodName()
                    + "_" + timestamp
                    + "_" + UUID.randomUUID().toString().substring(0, 8)
                    + ".png";

            Path destination = screenshotDirectory.resolve(fileName);


            // Save screenshot
            Files.write(destination, screenshot);

            logger.info("Failure screenshot saved: " + destination);


            // Attach screenshot to Extent Report
            if (extentTest.get() != null) {

                extentTest.get().addScreenCaptureFromPath(
                        destination.toAbsolutePath().toString(),
                        "Failure Screenshot"
                );

                logger.info("Screenshot attached to Extent Report");

            }

        }
        catch (IOException e) {

            logger.error("Screenshot could not be saved", e);

        }
        catch (Exception e) {

            logger.error("Screenshot capture failed", e);

        }

    }


    // Flush Extent Report
    @Override
    public void onFinish(ISuite suite) {

        if (extent != null) {

            extent.flush();

            logger.info("Extent Report generated successfully");

        }

        logger.info("Test Suite Finished: " + suite.getName());

    }

}