package com.trannguyendiemhanh.orangehrm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Open browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open TLU login page
        driver.get("https://sinhvien1.tlu.edu.vn/#/login");

        // Wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait username field
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));

        // Enter username
        driver.findElement(By.id("username"))
                .sendKeys("2351067093");

        // Enter password
        driver.findElement(By.id("password"))
                .sendKeys("079305013483TNDh");

        // Click login button
        driver.findElement(By.xpath("//button[contains(text(),'Đăng nhập')]"))
                .click();

        // Wait after login
        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print current URL
        System.out.println(driver.getCurrentUrl());

        // driver.quit();
    }
}