package base;

import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.LoggerUtils;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        LoggerUtils.info("Launching browser");

        // Step 1: initialize driver
        DriverFactory.initDriver();

        // Step 2: get driver instance
        driver = DriverFactory.getDriver();

        LoggerUtils.info("Driver initialized successfully");
    }

    @AfterMethod
    public void tearDown() {

        LoggerUtils.info("Closing browser");

        DriverFactory.quitDriver();
    }
}