package org.veeva.selenium.base;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.veeva.selenium.exceptions.BrowserNotSupportedException;

import java.net.MalformedURLException;

/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * BaseTest: All Functional Test Classes will extend BaseTest to get require setup/objects
 * Contains:
 *          beforeSuite(), beforeMethod(), afterMethod(), afterSuite() etc
 *          Above methods do/provide require setup for each test class/method
 *
 *          beforeMethod(): setup WebDriver instance based on project run configurations
 *          afterMethod():  quit/close WebDriver instance after each test method execution
 */
public class BaseTest {

    Logger logger = Logger.getLogger(BaseTest.class);
    protected static ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

    public static WebDriver getDriver(){
        return threadLocalDriver.get();
    }

    @BeforeSuite
    public void beforeSuit(){
    }

    /**
     * beforeMethod: TestNG annotated method.
     *      It will get executed before each test method execution: do the below actions:
     *          WebDriver initialization
     *          Maximized window
     *          Setting WebDriver object ref to ITestResult
     * @param result: ITestResult setting-up driver instance to re-use(ex: screenshot capture) after test failure
     * @throws Exception
     */
    @BeforeMethod
    public void beforeMethod(ITestResult result) throws BrowserNotSupportedException, MalformedURLException {
        DriverFactory driverFactory = new DriverFactory();
        logger.debug("Initializing driver");
        threadLocalDriver.set(driverFactory.initDriver());
        logger.info("Maximizing window");
        threadLocalDriver.get().manage().window().maximize();
        logger.debug("Before Test Thread ID: "+Thread.currentThread().getId());
        result.setAttribute("WebDriver", getDriver());
    }

    /**
     * afterMethod: TestNG annotated method.
     *      It will get executed after each test method execution: do the below actions:
     *          Terminating WebDriver instance
     * @throws InterruptedException
     */
    @AfterMethod
    public void afterMethod() throws InterruptedException {
        logger.debug("Terminating driver");
        getDriver().quit();
        logger.debug("After Test Thread ID: "+Thread.currentThread().getId());
        threadLocalDriver.remove();
        logger.debug("Driver terminated");
    }
}
