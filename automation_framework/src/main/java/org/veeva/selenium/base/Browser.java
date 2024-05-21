package org.veeva.selenium.base;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;

/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * Browser interface: As part of Factory Design Pattern
 *      All supported browser managers will implement this Browser interface.
 *          methods to implement:
 *              -> createDriver() - instantiating the driver
 *              -> getOptions() - setting and getting the browser options
 *      Currently supported browsers which implementing:
 *          ChromeDriverManager
 *          FirefoxDriverManager
 *
 *      In Future if we need to support any other browser, create new browser driver manager class
 *      and implement methods: createDriver(), getOptions()
 *
 */
public interface Browser {

    public WebDriver createDriver();

    public MutableCapabilities getOptions();

}
