/**
 * Author: Ravi Alane
 * Date:20/05/24
 */

package tests;

import org.apache.log4j.Logger;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import org.veeva.selenium.base.BaseTest;
import org.veeva.selenium.util.AllureReportUtil;
import org.veeva.selenium.util.FileUtil;
import pages.NewsAndFeaturesPage;
import pages.WarriorsHomePage;
import pages.WarriorsShopMensPage;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

public class WarriorsShopMensTest extends BaseTest {

    Logger logger = Logger.getLogger(WarriorsShopMensTest.class);

    /**
     * Test Case: Capture and store all Men's Jackets info(Price, Title, Top Seller) in a file
     *  1. Load Warriors home page
     *  2. Navigate to Shop Men's page (Hover on Shop >> Men's)
     *  3. Switch to new tab/window
     *  4. Validate by default Men's filter is selected
     *  5. Click on Jackets filter
     *  6. Validate Jackets filter is selected and shown under filters selected section
     *  7. Navigating to each page and capture Jackets info (Price, Title, Top Seller)
     *  8. Store it in a file
     *  9. Attach file to Report
     * @param iTestContext
     * @throws IOException
     */
    @Test
    public void testCaptureMensShopJacketsInfo(ITestContext iTestContext) throws IOException {
        logger.debug("Navigating to Warriors home page");
        WarriorsHomePage warriorsHomePage = new WarriorsHomePage(getDriver());

        logger.debug("Capturing currentWarriors home page window handle");
        String warriorHomePageHandle = getDriver().getWindowHandle();

        logger.debug("Navigating to Shop Men's page");
        WarriorsShopMensPage warriorsShopMens = warriorsHomePage.navigateToMensShopPage();

        logger.debug("Switching to newly opened Shop Men's page window");
        Set<String> allWindowHandles = getDriver().getWindowHandles();
        for (String handle : allWindowHandles) {
            if (!handle.equals(warriorHomePageHandle)){
                getDriver().switchTo().window(handle);
            }
        }

        logger.debug("Shop Men's page: Validating Men's filter selected by default");
        warriorsShopMens.validateMensFilterSelection();

        logger.debug("Shop Men's page: selecting Jackets filter and validating filter selection");
        warriorsShopMens.checkJacketsFilter();

        logger.debug("Shop Men's page: Getting all Jackets title, price and Top seller info across pagination");
        List<String> jacketsInfo = warriorsShopMens.paginateAndGetItemsInfo();

        File file = FileUtil.writeListToFile(FileUtil.generateNameForFileOrScreenshot(iTestContext.getName()), jacketsInfo);
        AllureReportUtil.attachFileToTheReport("All Jackets Info", file);
    }
}
