package pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.veeva.selenium.base.BasePage;

import java.util.ArrayList;
import java.util.List;

/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * WarriorsShopMensPage:
 *  PageObjectModel pattern without PageFactory
 */
public class WarriorsShopMensPage extends BasePage {

    Logger logger = Logger.getLogger(WarriorsShopMensPage.class);

    public WebElement mensFilterSelection(){
        return driver.findElement(By.xpath("//div[@class='filter-selector-container']//a[@data-trk-id='men']"));
    }

    public WebElement jacketsFilterSelection(){
        return driver.findElement(By.xpath("//div[@class='filter-selector-container']//a[@data-trk-id='jackets']"));
    }

    public WebElement jacketsFilter(){
        return driver.findElement(By.xpath("//div[@data-trk-id='all-departments']//li/a[@data-trk-id='jackets']"));
    }

    List<WebElement> paginationElements(){
        return driver.findElements(By.xpath("//div[@class='product-grid-top-area']//div[@class='page-list']/div/ul[@class='pagination-list-container']/li[contains(@class, 'show-for-large')]/a"));
    }

    WebElement paginationButtons(int index){
        return driver.findElement(By.xpath(String.format("//div[@class='product-grid-top-area']//div[@class='page-list']/div/ul[@class='pagination-list-container']/li[contains(@class, 'show-for-large')][%s]/a", index)));
    }

    WebElement paginationButtonSelected(){
        return driver.findElement(By.xpath("//div[@class='product-grid-top-area']//div[@class='page-list']/div/ul[@class='pagination-list-container']/li[contains(@class, 'selected show-for-large')]/a"));
    }

    public WebElement getPrice(int index){
        try {
            return driver.findElement(By.xpath(String.format("//div[@data-trk-id='product-grid']//div[contains(@class, 'product-grid-container')]/div[2]/div[%s]//div[@class='price-card']//span[@class='money-value']/span[1]", index)));
        }catch(NoSuchElementException e){
            logger.error("Price element not found at index : " + index);
        }
        return null;
    }

    public WebElement getTitle(int index){
        try {
            return driver.findElement(By.xpath(String.format("//div[@data-trk-id='product-grid']//div[contains(@class, 'product-grid-container')]/div[2]/div[%s]//div[@class='product-card-title']/a", index)));
        }catch(NoSuchElementException e){
            logger.error("Title element not found at index : " + index);
        }
        return null;
    }

    public WebElement getTopSeller(int index){
        try {
            return driver.findElement(By.xpath(String.format("//div[@data-trk-id='product-grid']//div[contains(@class, 'product-grid-container')]/div[2]/div[%s]//div[@class='product-vibrancy-container']//span/span[@class='top-seller-vibrancy-message']/..", index)));
        }catch(NoSuchElementException e){
        }
        return null;
    }

    public WebElement totalItemsCount(){
        return driver.findElement(By.xpath("//div[@class='page-count']/div"));
    }

    public WebElement pageSizeSelectedItemsCount(){
        return driver.findElement(By.xpath("//div[@class='page-size-select']//input[@name='page-size']"));
    }

    public WarriorsShopMensPage(WebDriver driver){
        super(driver);
    }

    /**
     * Method to validate Men's filter selection by default after navigating through Shop Men's tab
     */
    public void validateMensFilterSelection(){
        logger.debug("Waiting until Men's filter selection to be visible");
        fluentWait.until(ExpectedConditions.visibilityOf(mensFilterSelection()));
    }

    /**
     * Method to validate Jackets filter in filters selected section
     */
    public void checkJacketsFilter(){
        logger.debug("Waiting until Jackets radio button filter to be visible");
        fluentWait.until(ExpectedConditions.visibilityOf(jacketsFilter()));

        logger.debug("Select/Click Jackets radio button filter");
        jacketsFilter().click();

        logger.debug("Waiting until Jackets filter selection to be visible");
        fluentWait.until(ExpectedConditions.visibilityOf(jacketsFilterSelection()));
    }


    /**
     * Method to fetch List (Price, Title, TopSeller) of all items present in current page
     * @param size
     * @return
     */
    public List<String> getItemsInformationFromCurrentPage(int size){
        List<String> list = new ArrayList<>();
        for(int index=1;index<=size;index++){
            StringBuilder s = new StringBuilder();
            WebElement title = getTitle(index);
            WebElement price = getPrice(index);
            WebElement topSeller = getTopSeller(index);
            s.append(title != null ? title.getAttribute("title")+",": ",");
            s.append(price != null ? price.getText()+",": ",");
            s.append(topSeller != null ? topSeller.getText()+",": ",");
            list.add(s.toString());
        }
        return list;
    }

    /**
     * Method to get Pagination count
     * @return
     */
    public int paginationElementsCount(){
        return paginationElements().size();
    }

    /**
     * Method to fetch List (Price, Title, TopSeller) of all items present under all paginated pages
     * @return
     */
    public List<String> paginateAndGetItemsInfo(){
        int count = paginationElementsCount();
        int totalItemsCount = Integer.parseInt(totalItemsCount().getText().split("of ")[1]);
        int pageSelectedCount = Integer.parseInt(pageSizeSelectedItemsCount().getAttribute("value"));
        List<String> list = getItemsInformationFromCurrentPage(pageSelectedCount);
        for(int index=2; index<=count; index++){
            WebElement pageButton = paginationButtons(index);
            pageButton.click();
            WebElement pageButtonSelected = paginationButtonSelected();
            fluentWait.until(ExpectedConditions.visibilityOf(pageButtonSelected));
            int num = index!=count ? pageSelectedCount : totalItemsCount-index*pageSelectedCount;
            list.addAll(getItemsInformationFromCurrentPage(num));
        }
        return list;
    }
}
