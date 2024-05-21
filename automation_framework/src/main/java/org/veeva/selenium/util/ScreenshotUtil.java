package org.veeva.selenium.util;

import io.qameta.allure.Allure;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

/**
 * Author: Ravi Alane
 * Date:21/05/24
 *
 * Contains util method related to screenshots
 */
public class ScreenshotUtil {
    WebDriver driver;
    Logger logger = Logger.getLogger(ScreenshotUtil.class);

    public ScreenshotUtil(WebDriver driver){
        this.driver = driver;
    }

    /**
     * Capture screenshot based on custom file name passed and attach to Allure report
     * @param fileName: Custom file name for screenshot to be stored
     */
    public void captureScreenshot(String fileName){
        logger.debug("Creating screenshot and attaching to Allure report");
        Allure.addAttachment(fileName,
                new ByteArrayInputStream(
                        ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES))
        );
    }
}
