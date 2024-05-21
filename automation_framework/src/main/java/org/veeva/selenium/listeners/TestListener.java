package org.veeva.selenium.listeners;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.veeva.selenium.util.FileUtil;
import org.veeva.selenium.util.ScreenshotUtil;

/**
 * Author: Ravi Alane
 * Date:21/05/24
 *
 * TestListener class implementing ITestListener to do require tasks on pre/post test run
 */
public class TestListener implements ITestListener {

    Logger logger = Logger.getLogger(TestListener.class);

    /**
     * Method will capture screenshot and attach to Allure report on post test failure
     * @param result
     */
    @Override
    public void onTestFailure(ITestResult result) {
        ITestListener.super.onTestFailure(result);
        WebDriver driver = null;

        logger.info("OnTestFailure: Getting test name");
        driver = (WebDriver) result.getAttribute("WebDriver");
        String testName = result.getName().toString().trim();

        ScreenshotUtil sUtil = new ScreenshotUtil(driver);
        logger.debug("Building screenshot name on test failure");
        String screenshotName = FileUtil.generateNameForFileOrScreenshot(testName);
        logger.debug("Capture the screenshot and attach to test on report");
        sUtil.captureScreenshot(screenshotName);
    }
}
