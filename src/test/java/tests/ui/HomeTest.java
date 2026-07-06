package tests.ui;

import base.BaseTest;
import factory.DriverFactory;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    @Test
    public void openHomePage() {

        DriverFactory.getDriver().get("http://localhost:8080");

        String title = DriverFactory.getDriver().getTitle();

        System.out.println("Page Title: " + title);

        assert title != null;
    }
}