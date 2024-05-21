package org.veeva.selenium.base;

import org.apache.log4j.Logger;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.veeva.selenium.exceptions.BrowserNotSupportedException;

import java.net.MalformedURLException;
import java.net.URL;


/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * DriverFactory:
 *      initDriver(): return local/remote WebDriver instance based on Project run config target
 *          and BrowserFactory.getBrowserManager()
 */
public class DriverFactory {

    Logger logger = Logger.getLogger(DriverFactory.class);

    /**
     * Method will return WebDriver instance base on run config target
     *      target:
     *          local-> return WebDriver instance to run in local using BrowserFactory
     *          remote-> return WebDriver remoe instance to run in remote grid using BrowserFactory
     * @return
     * @throws BrowserNotSupportedException
     * @throws MalformedURLException
     */
    public WebDriver initDriver() throws BrowserNotSupportedException, MalformedURLException {

        String target = SystemProperties.target;
        logger.info("Instantiating driver based on target type");
        switch (target.toLowerCase()) {
            case "local":
                logger.debug("local instance is being created");
                return createLocalInstance();
            case "remote":
                logger.debug("remote instance is being created");
                return createRemoteInstance(BrowserFactory.getBrowserManager().getOptions());
            default:
                throw new BrowserNotSupportedException();
        }
    }

    /**
     *
     * @return WebDriver
     */
    private WebDriver createLocalInstance() {
        logger.debug("Creating and returning local driver");
        return BrowserFactory.getBrowserManager().createDriver();
    }

    /**
     *  Creates RemoteWebDriver based on capabilities from BrowserFactory
     * @param capabilities
     * @return WebDriver
     * @throws MalformedURLException
     */
    private WebDriver createRemoteInstance(MutableCapabilities capabilities) throws MalformedURLException {
        logger.debug("Creating and returning remote driver");
        URL grid_url = new URL(SystemProperties.grid_url);
        return new RemoteWebDriver(grid_url, capabilities);
    }

}
