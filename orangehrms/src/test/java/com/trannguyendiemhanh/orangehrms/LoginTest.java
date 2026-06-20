package com.trannguyendiemhanh.orangehrms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        // Setup Chrome Driver
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-blink-features=AutomationControlled");

        // Open Chrome
        WebDriver driver = new ChromeDriver(options);

        // Maximize window
        driver.manage().window().maximize();

        // Open OrangeHRM Demo
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Fill login form automatically
        wait.until(ExpectedConditions.elementToBeClickable(By.name("username"))).sendKeys("Admin");
        wait.until(ExpectedConditions.elementToBeClickable(By.name("password"))).sendKeys("admin123");
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))).click();

        // Wait for body/dashboard page to appear
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        // Print title and URL after login
        System.out.println("Title : " + driver.getTitle());
        System.out.println("URL : " + driver.getCurrentUrl());

        // Wait a short time so the page is visible before closing
        Thread.sleep(5000);

        // Close browser
        driver.quit();
    }
}