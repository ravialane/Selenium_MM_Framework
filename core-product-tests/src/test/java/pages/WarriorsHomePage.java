package pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.*;
import org.veeva.selenium.base.BasePage;

import java.time.Duration;

/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * WarriorsHomePage:
 *  PageFactory design pattern
 */
public class WarriorsHomePage extends BasePage {

    Logger logger = Logger.getLogger(WarriorsHomePage.class);

    @FindBy(xpath="//a[@href='https://shop.warriors.com/']/span[contains(text(),'Shop')]")
    WebElement shop;

    @FindBy(xpath="//li[@role='menuitem']//li[@role='menuitem']//a[@title=\"Men's\"]")
    WebElement shopMens;

    @FindBy(xpath="//div[@role='dialog']/div/div")
    WebElement presaleTickerDialogClose;

    @FindBy(xpath="//a[@class=' style__link_2QXEv']")
    WebElement menuDropDown;

    @FindBy(xpath = "//a[@title='News & Features']")
    WebElement newsAndFeatures;

    /**
     * Constructor:
     *  PageFactory.initElements
     *  Navigating to warriors home page
     * @param driver
     */
    public WarriorsHomePage(WebDriver driver){
        super(driver);
        logger.debug("navigating to warriors home page");
        driver.get("https://www.nba.com/warriors/");
    }

    /**
     * Method to navigate to Men's Shop Page:
     *  Close if PreSale dialog present on home page
     *  Hover on Shop menu
     *  Click on Mens tab
     *  Switch to new tab/window
     *  returning WarriorsShopMensPage page object instance
     * @return
     */
    public WarriorsShopMensPage navigateToMensShopPage(){
        Actions actions = new Actions(driver);
        logger.debug("Waiting for shop navigation menu");
        fluentWait.until(ExpectedConditions.visibilityOf(shop));

        logger.debug("Closing Presale ticket dialog if present");
        closePresaleTicketDialog();

        logger.debug("Moving to Shop menu element and waiting for Men's dropdown");
        actions.moveToElement(shop).build().perform();
        fluentWait.until(ExpectedConditions.elementToBeClickable(shopMens));

        logger.debug("Clicking on Men's dropdown");
        shopMens.click();
        return new WarriorsShopMensPage(driver);
    }

    /**
     * Method to close PreSale dialog if present
     */
    public void closePresaleTicketDialog(){
        logger.debug("Waiting for Presale ticket dialog");
        fluentWait.until(ExpectedConditions.visibilityOf(presaleTickerDialogClose));
        logger.debug("If Presale ticket dialog present -> close it");
        try{
            if(presaleTickerDialogClose.isDisplayed()){
                presaleTickerDialogClose.click();
            }
        }catch(NoSuchElementException e){

        }
    }

    /**
     * Method to navigate to News and Features Page
     *  Hover on ...
     *  Click on News and Features
     *  returning NewsAndFeaturesPage page object instance
     * @return
     */
    public NewsAndFeaturesPage navigateToNewsAndFeaturesPage(){
        logger.debug("Waiting for ... menu to be visible");
        Actions actions = new Actions(driver);
        fluentWait.until(ExpectedConditions.visibilityOf(menuDropDown));

        logger.debug("Closing Presale ticket dialog if present");
        closePresaleTicketDialog();

        logger.debug("Moving to ... menu element until its clickable");
        actions.moveToElement(menuDropDown).build().perform();
        fluentWait.until(ExpectedConditions.elementToBeClickable(newsAndFeatures));

        logger.debug("Moving to ... and click");
        newsAndFeatures.click();
        
        return new NewsAndFeaturesPage(driver);
    }
}