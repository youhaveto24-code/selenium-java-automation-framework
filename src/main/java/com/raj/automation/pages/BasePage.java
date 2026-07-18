package com.raj.automation.pages;

import com.raj.automation.driver.DriverFactory;
import com.raj.automation.waits.WaitFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    protected final Logger logger = LogManager.getLogger(getClass());

    protected WebDriver driver() {
        return DriverFactory.getDriver();
    }

    protected void click(By locator, String elementName) {

        logger.info("Clicking {}", elementName);

        WaitFactory.waitForClickable(locator).click();
    }

    protected void type(By locator, String elementName, String text) {

        logger.info("Entering {}", elementName);

        WebElement element = WaitFactory.waitForVisibility(locator);

        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator, String elementName) {

        logger.info("Reading text from {}", elementName);

        return WaitFactory.waitForVisibility(locator).getText();
    }

    protected boolean isDisplayed(By locator, String elementName) {

        logger.info("Verifying {} is displayed", elementName);

        return WaitFactory.waitForVisibility(locator).isDisplayed();
    }
}