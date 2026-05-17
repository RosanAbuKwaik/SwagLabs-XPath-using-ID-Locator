package com.automation.testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CourseraLoginTest {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.coursera.org/?authMode=login");
            driver.manage().window().maximize();
            Thread.sleep(5000);
            driver.findElement(By.id("search-autocomplete-input"));
            System.out.println("WebElement found successfully using ID");
            Thread.sleep(5000);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {
            driver.quit();
        }
    }
}