package com.company.base;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.company.utilities.ConfigReader;
import com.company.utilities.Log;

public class BaseTest {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    protected String browserName;

    private static final Logger logger = Log.getLogger();

    public WebDriver getDriver() {
        return driver.get();
    }

    public String getBrowserName() {
        return browserName;
    }

    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser) {

        logger.info("========== Test Execution Started ==========");

        logger.info("Initializing browser: " + browser);

        WebDriver webDriver;

        if (browser.equalsIgnoreCase("chrome")) {

            webDriver = new ChromeDriver();
            browserName = "Chrome";

        } else if (browser.equalsIgnoreCase("firefox")) {

            webDriver = new FirefoxDriver();
            browserName = "Firefox";

        } else if (browser.equalsIgnoreCase("edge")) {

            webDriver = new EdgeDriver();
            browserName = "Edge";

        } else {

            logger.error("Invalid browser name: " + browser);
            throw new RuntimeException("Invalid browser: " + browser);

        }

        driver.set(webDriver);

        logger.info(browserName + " browser launched successfully");

        getDriver().manage().window().maximize();

        logger.info("Browser window maximized");

        int implicitWait = Integer.parseInt(
                ConfigReader.getProperty("implicitWait")
        );

        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(implicitWait));

        logger.info("Implicit wait configured: " + implicitWait + " seconds");

        getDriver().get(ConfigReader.getProperty("url"));

        logger.info("Application opened: " + ConfigReader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        WebDriver webDriver = getDriver();

        if (webDriver != null) {

            logger.info("Closing browser: " + browserName);

            webDriver.quit();

            logger.info("Browser closed successfully");

            driver.remove();
        }

        logger.info("========== Test Execution Completed ==========");
    }
}