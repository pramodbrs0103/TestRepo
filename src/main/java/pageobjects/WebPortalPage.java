package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class WebPortalPage {
    static WebDriver driver;

    public WebPortalPage(WebDriver driver) {
        WebPortalPage.driver = driver;
    }

    public WebElement marketplaceTab() {
        return driver.findElement(By.xpath("//span[text()='Web Portals']"));
    }

    public WebElement conventionalWeb() {
        return driver.findElement(By.xpath("//h3[text()='Conventional Website']/following-sibling::div[text()='View']"));
    }

    public WebElement categoryDropdown() {
        return driver.findElement(By.xpath("//span[text()='Ramadan Offers']/ancestor::div[contains(@class,'el-tree-node')]//span[text()='Online food delivery']"));
    }

    public WebElement addOfferButton() {
        return driver.findElement(By.xpath("//button/span[contains(text(),'Add Offers')]"));
    }

    public WebElement offerNameField() {
        return driver.findElement(By.xpath("(//input[@placeholder='Offer Name'])[2]"));
    }
    public WebElement offerNameField1() {
    	 return driver.findElement(By.xpath("(//input[@placeholder='Offer Name'])[1]"));
    }

    public WebElement searchButton() {
        return driver.findElement(By.xpath("//button/span[text()='Search']"));
    }
    public WebElement searchButton1() {
        return driver.findElement(By.xpath("(//button/span[contains(text(),'Search')])[1]"));
    }
    

    public WebElement selectFirstOffer() {
        return driver.findElement(By.xpath("(//h2[contains(text(),'Special Offer ')])[1]"));
    }

    public WebElement confirmAddBtn() {
        return driver.findElement(By.xpath("//button/span[contains(text(),'Confirm')]"));
    }

    public WebElement offerTable() {
        return driver.findElement(By.xpath("//table[contains(@class,'el-table__body')]"));
    }

    public WebElement offerTypeDropdown() {
        return driver.findElement(By.xpath("(//input[@placeholder='All'])[1]"));
    }
}
