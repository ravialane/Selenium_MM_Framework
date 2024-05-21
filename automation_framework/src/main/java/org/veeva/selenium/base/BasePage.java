package org.veeva.selenium.base;

import org.apache.log4j.Logger;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

/**
 * Author: Ravi Alane
 * Date:21/05/24
 *
 * BasePage: All Pages will extend this class
 *  Initializing driver and PageFactory.initElements
 *  Initializing fluentWait can be used across other extending pages
 */
public class BasePage {

    protected WebDriver driver;
    protected FluentWait<WebDriver> fluentWait;
    Logger logger = Logger.getLogger(BasePage.class);

    /**
     * BasePage constructor
     *  Initializing driver and PageFactory.initElements
     *  Initializing fluentWait can be used across other extending pages
     * @param driver
     */
    public BasePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 5), this);

        logger.debug("Initializing fluentWait");
        fluentWait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class);
    }
}
