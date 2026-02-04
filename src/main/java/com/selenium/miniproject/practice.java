package com.selenium.miniproject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://tripadvisor.in");
        WebElement search=driver.findElement(By.xpath("//*[@id=\"lithium-root\"]/main/div[3]/div/div/div[2]/div/form/div/div/div/div/input"));
        search.sendKeys("Cruise");
        search.sendKeys(Keys.RETURN);
    }
}
