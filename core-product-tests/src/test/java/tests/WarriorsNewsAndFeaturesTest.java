package tests;

import org.apache.log4j.Logger;
import org.testng.annotations.Test;
import org.veeva.selenium.base.BaseTest;
import pages.NewsAndFeaturesPage;
import pages.WarriorsHomePage;

/**
 * Author: Ravi Alane
 * Date:21/05/24
 */
public class WarriorsNewsAndFeaturesTest extends BaseTest {

    Logger logger = Logger.getLogger(WarriorsShopMensTest.class);
    /**
     * Test Case: Count Total number of Videos and Videos >=3d present under News & Features page
     *  1. Load Warriors home page
     *  2. Navigate to News & Features page page (Hover on ... >> News & Features)
     *  3. ScrollDown to bottom of the page till all video content gets loaded
     *  4. Count Total number of videos
     *  5. Count Number of videos >=3d (needs to handle hours, days, months)
     *
     * @throws InterruptedException
     */
    @Test
    public void testNewsAndFeaturesVideosCount() throws InterruptedException {
        logger.debug("Navigating to Warriors home page");
        WarriorsHomePage warriorsHomePage = new WarriorsHomePage(getDriver());

        logger.debug("Navigating to News and Features under ... menu");
        NewsAndFeaturesPage newsAndFeatures = warriorsHomePage.navigateToNewsAndFeaturesPage();

        logger.info("Total number of Videos Feeds: " + newsAndFeatures.getVideoCardsCount());
        logger.info("Number of videos feeds those are present in the page >= 3d: " + newsAndFeatures.getVideoCardsXDaysAgo(3));
    }
}
