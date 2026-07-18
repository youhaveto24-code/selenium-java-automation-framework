package com.raj.automation.pages;

import com.raj.automation.config.ConfigReader;
import com.raj.automation.constants.FrameworkConstants;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private By signupLoginLink =
            By.cssSelector("a[href='/login']");

    public HomePage open() {

        driver().get(
                ConfigReader.get(FrameworkConstants.BASE_URL));

        return this;
    }

    public LoginPage clickSignupLogin() {

        click(
                signupLoginLink,
                "Signup/Login Button"
        );

        return new LoginPage();
    }
}