/**
 * Author: Ravi Alane
 * Date:20/05/24
 */

package org.veeva.selenium.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * ChromeDriverManager: Factory Design Pattern implementing Browser interface
 *      createDriver() -> return chromeDriver
 *      getOptions() -> return chromeOptions
 */
public class ChromeDriverManager implements Browser {

    Logger logger = Logger.getLogger(ChromeDriverManager.class);

    /**
     * @return return chromeDriver
     */
    @Override
    public WebDriver createDriver() {
        logger.debug("Inside ChromeDriverManager: createDriver");
        return WebDriverManager.chromedriver().capabilities(getOptions()).create();
    }

    /**
     *
     * @return return chromeOptions
     */
    @Override
    public MutableCapabilities getOptions() {
        logger.debug("Inside ChromeDriverManager: setting-up options");
        ChromeOptions chromeOptions = new ChromeOptions();
//        chromeOptions.addArguments("--incognito");
        chromeOptions.addArguments("--remote-allow-origins=*");
        chromeOptions.addArguments("--ignore-ssl-errors=yes");
        chromeOptions.addArguments("--ignore-certificate-errors");
        return chromeOptions;
    }
}
