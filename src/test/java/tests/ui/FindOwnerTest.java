package tests.ui;

import base.BaseTest;
import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.LoggerUtils;

import java.time.Duration;

public class FindOwnerTest extends BaseTest {

    @Test
    public void verifyFindOwnerPage() throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();

        LoggerUtils.info("Opening PetClinic URL");

        driver.get("http://localhost:8080");


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        LoggerUtils.info("Clicking Find Owners link");

        // Wait & click Owners menu
        WebElement ownersMenu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(),'Find Owners')]")
                )
        );
        ownersMenu.click();

        Thread.sleep(20);

        // Wait & click Find Owners
        WebElement findOwners = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Find Owner')]")
                )
        );
        findOwners.click();

        Thread.sleep(9000);

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(text(),'Owners')]")
                )
        );

        Thread.sleep(2000);

        // Validate page title contains "Owners"
        LoggerUtils.info("Comparing Find Owners Heading");
        Assert.assertTrue(heading.isDisplayed());
    }
}
