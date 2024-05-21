package pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.veeva.selenium.base.BasePage;
import org.veeva.selenium.util.JavaScriptUtil;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * NewsAndFeaturesPage:
 *  PageFactory
 */
public class NewsAndFeaturesPage extends BasePage {

    Logger logger = Logger.getLogger(NewsAndFeaturesPage.class);

    @FindBy(xpath="//head[@class='at-element-marker']")
    WebElement newsAndFeaturesPage;

    @FindBy(xpath="//div[@data-testid='heading']/h3[contains(text(), 'VIDEOS')]")
    WebElement videosSection;

    @FindBy(xpath="//main/div[3]//ul/li")
    List<WebElement> videoCards;

    @FindBy(xpath="//main/div[3]//ul//time[@datetime]")
    List<WebElement> videoCardsDaysAgo;

    public NewsAndFeaturesPage(WebDriver driver){
        super(driver);
    }

    /**
     * Method to get total number of videos present
     * @return
     */
    public int getVideoCardsCount(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        JavaScriptUtil.scrollDownPageJs(js);
        logger.debug("Getting and returning count of total video section");
        return videoCards.size();
    }

    /**
     * Method to get number of videos present which >=3d
     * @return
     */
    public int getVideoCardsXDaysAgo(int days){
        logger.debug("Getting and returning count of video sections >3d");
        List<Integer> daysList=  videoCardsDaysAgo.stream()
                .map(WebElement::getText)
                .filter(s -> s.endsWith("d"))
                .map(s->s.substring(0, s.length()-1))
                .map(Integer::valueOf)
                .filter(v -> v>=3)
                .collect(Collectors.toList());
        List<String> monthsList=  videoCardsDaysAgo.stream()
                .map(WebElement::getText)
                .filter(s -> s.endsWith("mo"))
                .collect(Collectors.toList());
        return daysList.size() + monthsList.size();
    }
}
