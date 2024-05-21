package org.veeva.selenium.base;

import org.apache.log4j.Logger;
import org.veeva.selenium.exceptions.BrowserNotSupportedException;

/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * BrowserFactory: FactoryDesign pattern
 *      Contains method to getBrowserManager() based on Project run config browser
 */
public class BrowserFactory {

    public static String browserType = SystemProperties.browser;
    public static Logger logger = Logger.getLogger(BrowserFactory.class);

    /**
     * Private constructor
     */
    private BrowserFactory(){
    }

    /**
     * This method will create respective browser driver manager object based on Project run config browser
     *  Client then class createDriver() and getOptions() method to instantiate WebDriver object.
     * @return
     */
    public static Browser getBrowserManager() {
        logger.info("Creating respective browser manager object based on browser type");
        switch(browserType.toLowerCase()){
            case "chrome":
                return new ChromeDriverManager();
            case "firefox":
                return new FirefoxDriverManager();
            default:
                logger.error("Request browser type not supported");
                throw new BrowserNotSupportedException();
        }
    }
}
