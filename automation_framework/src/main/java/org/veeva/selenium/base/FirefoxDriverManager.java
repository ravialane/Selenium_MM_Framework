package org.veeva.selenium.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * FirefoxDriverManager: Factory Design Pattern implementing Browser interface
 *      createDriver() -> return firefoxDriver
 *      getOptions() -> return firefoxOptions
 */
public class FirefoxDriverManager implements Browser {

    Logger logger = Logger.getLogger(FirefoxDriverManager.class);

    /**
     *
     * @return return firefoxDriver
     */
    @Override
    public WebDriver createDriver() {
        logger.debug("Inside FirefoxDriverManager: createDriver");
        return WebDriverManager.firefoxdriver().capabilities(getOptions()).create();
    }

    /**
     *
     * @return return firefoxOptions
     */
    @Override
    public MutableCapabilities getOptions() {
        logger.debug("Inside FirefoxDriverManager: setting-up options");
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--headless");
        return firefoxOptions;
    }
}