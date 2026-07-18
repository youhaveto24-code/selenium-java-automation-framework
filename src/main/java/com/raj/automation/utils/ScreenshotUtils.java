package com.raj.automation.utils;

import com.raj.automation.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static String captureScreenshot(String testName) {

        File source = ((TakesScreenshot) DriverFactory.getDriver())
                .getScreenshotAs(OutputType.FILE);

        String fileName = testName + "_" + System.currentTimeMillis() + ".png";

        Path destination = Paths.get("screenshots", fileName);

        try {
            Files.createDirectories(destination.getParent());
            Files.copy(source.toPath(), destination);
        } catch (IOException e) {
            throw new RuntimeException("Unable to save screenshot", e);
        }

        return destination.toString();
    }
}