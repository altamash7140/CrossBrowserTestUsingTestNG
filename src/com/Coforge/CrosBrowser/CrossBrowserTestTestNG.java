package com.Coforge.CrosBrowser;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


import library.Reusability;

public class CrossBrowserTestTestNG {

    WebDriver driver;
    String baseUrl = "https://www.login.hiox.com/login?referrer=easycalculation.com";

    @Parameters("browserName")
    @BeforeTest
    public void setup(String browserName) {

        System.out.println("Browser name is : " + browserName);

        if (browserName.equalsIgnoreCase("Chrome")
                || browserName.equalsIgnoreCase("GC")
                || browserName.equalsIgnoreCase("Google Chrome")) {

            driver = new ChromeDriver();
            driver.manage().window().maximize();

        } else if (browserName.equalsIgnoreCase("FF")
                || browserName.equalsIgnoreCase("Firefox")
                || browserName.equalsIgnoreCase("Mozilla")) {

            driver = new FirefoxDriver();
            driver.manage().window().maximize();

        } else if (browserName.equalsIgnoreCase("Edge")
                || browserName.equalsIgnoreCase("EG")
                || browserName.equalsIgnoreCase("Microsoft Edge")) {

            driver = new EdgeDriver();
            driver.manage().window().maximize();

        } else {
            System.out.println("Sorry, this browser is not supported: " + browserName);
        }
    }

    @Test
    public void BrowserTest() {

       
        if (driver == null) {
            System.out.println("Driver is null. Please check browserName parameter in testng.xml");
            return;
        }

        driver.get(baseUrl);
        Reusability.capturedScreenShot(driver, "1.Login to easy calculation application");

        driver.findElement(By.id("log_email")).sendKeys("99889898989");
        driver.findElement(By.id("log_password")).sendKeys("Altamash@70111");
        driver.findElement(By.xpath("//input[@name='log_submit']")).click();

        Reusability.capturedScreenShot(driver, "2.Logout to easy calculation application");
    }

    @AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}