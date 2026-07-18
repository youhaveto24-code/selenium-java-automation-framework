package com.raj.automation.listeners;

import com.raj.automation.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger logger =
            LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("========== TEST STARTED : {} ==========", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("========== TEST PASSED : {} ==========", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        logger.error("========== TEST FAILED : {} ==========",
                result.getName());

        String path =
                ScreenshotUtils.captureScreenshot(result.getName());

        logger.error("Screenshot saved at: {}", path);
    }
}