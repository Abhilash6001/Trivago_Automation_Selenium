package com.selenium.miniproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.List;

public class TrivagoTest {
    WebDriver driver;
    TrivagoActions trivago;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.trivago.in/");
        trivago = new TrivagoActions(driver);
    }

    @Test(priority = 0)
    public void hotelSearchFlow() throws InterruptedException {
        trivago.search("Pondicherry");
        trivago.selectDates("May", "2026", "2026-05-07", "2026-05-08");
        trivago.filterAndSort();
        trivago.captureScreenshot("Trivago_Outputs");
    }

    @Test(priority = 1)
    public void validateRatingOrder() {
        List<Double> ratings = trivago.getRatings();
        for (int i = 0; i < 10; i++) {
            Assert.assertTrue(ratings.get(i) >= ratings.get(i + 1),
                    "Rating at index " + i + " is not descending!");
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}