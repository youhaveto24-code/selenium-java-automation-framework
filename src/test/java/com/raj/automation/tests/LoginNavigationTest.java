package com.raj.automation.tests;

import com.raj.automation.base.BaseTest;
import com.raj.automation.config.ConfigReader;
import com.raj.automation.constants.FrameworkConstants;
import com.raj.automation.driver.DriverFactory;
import com.raj.automation.pages.HomePage;
import com.raj.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginNavigationTest extends BaseTest {

    @Test
    public void verifyUserCanNavigateToLoginPage() {

        HomePage homePage = new HomePage().open();

        LoginPage loginPage = homePage.clickSignupLogin();

//        Assert.assertTrue(
//                loginPage.isNewUserSignupDisplayed(),
//                "New User Signup section should be displayed."
//        );
        Assert.fail("Intentional failure");
    }
}