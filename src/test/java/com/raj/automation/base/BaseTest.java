package com.raj.automation.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    public void setup() {
        System.out.println("Opening Browser...");
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Closing Browser...");
    }
}
