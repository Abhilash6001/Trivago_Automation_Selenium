package com.selenium.miniproject;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TrivagoActions {
    WebDriver driver;
    WebDriverWait wait;

    public TrivagoActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }
    public void captureScreenshot(String fileName) {

        try {
            Thread.sleep(6000);
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
            String timestamp = LocalDateTime.now().format(dtf);
            File dest = new File("./screenshots/" + fileName + "_" + timestamp + ".png");
            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            System.out.println("Error saving screenshot: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error during screenshot capture: " + e.getMessage());
        }
    }
    public void search(String city) {
        WebElement destEl = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@placeholder='Where to?']")));
        destEl.click();
        destEl.sendKeys(city);
    }

    public void selectDates(String month, String year, String checkInDate, String checkOutDate) {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='search-form-calendar']"))).click();
        while (true) {
            String monthAndYear = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@data-testid='calendar-popover']//h3"))).getText();
            if (monthAndYear.contains(month) && monthAndYear.contains(year)) break;
            driver.findElement(By.xpath("//button[@data-testid='calendar-button-next']")).click();
        }
        driver.findElement(By.xpath("//button[@data-testid='valid-calendar-day-" + checkInDate + "']")).click();
        driver.findElement(By.xpath("//button[@data-testid='valid-calendar-day-" + checkOutDate + "']")).click();
    }

    public void filterAndSort() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='adults-amount-minus-button']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='guest-selector-apply']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='sorting_selector']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-testid='sorting-index-3']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='filters-popover-apply-button']"))).click();
    }

    public List<Double> getRatings() {
        By ratingLocator = By.xpath("//span[@itemprop='ratingValue']");
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(ratingLocator));
        List<WebElement> elements = driver.findElements(ratingLocator);
        List<Double> ratings = new ArrayList<>();
        for (WebElement el : elements) {
            ratings.add(Double.parseDouble(el.getText()));
        }
        return ratings;
    }
}