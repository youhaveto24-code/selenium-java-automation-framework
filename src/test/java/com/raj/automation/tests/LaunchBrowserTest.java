package com.raj.automation.tests;

import com.raj.automation.base.BaseTest;
import com.raj.automation.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LaunchBrowserTest extends BaseTest {

    @Test
    public void launchChrome() {

//        WebDriver driver = new ChromeDriver();
//
//        driver.get("https://automationexercise.com");
//
//        System.out.println("Title : " + driver.getTitle());
//
//        driver.quit();

      //  method -02

//        DriverFactory.initDriver();
//
//        DriverFactory.getDriver().get("https://automationexercise.com");
//
//        System.out.println(
//                DriverFactory.getDriver().getTitle()
//        );
//
//        DriverFactory.quitDriver();


        // method -3
        DriverFactory.getDriver().get("https://automationexercise.com");

        DriverFactory.getDriver()
                .findElement(By.cssSelector("a[href='/login']"))
                .click();

        System.out.println(
                DriverFactory.getDriver().getTitle()
        );

    }
}