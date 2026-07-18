package com.raj.automation.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final String NEW_USER_SIGNUP_HEADING =
            "New User Signup Heading";

    private final By newUserSignupHeading =
            By.xpath("//h2[text()='New User Signup!']");

    public boolean isNewUserSignupDisplayed() {

        return isDisplayed(
                newUserSignupHeading,
                NEW_USER_SIGNUP_HEADING
        );
    }
}