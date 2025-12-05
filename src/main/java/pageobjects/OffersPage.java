package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OffersPage {
	public static WebDriver driver;
	public OffersPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//span[contains(text(),\"Create Offer\")]")
	static WebElement createOffer;
	
	@FindBy(xpath="//div[@class='el-dialog__body']/div/div[1]")
	static WebElement fixedOffer;
	
	@FindBy(xpath="//div[@class='el-dialog__body']/div/div[2]")
	static WebElement discount;
	
	@FindBy(xpath="//div[@class='el-dialog__body']/div/div[3]")
	static WebElement freeformat;
	
	@FindBy(xpath="//div[@class='el-dialog__body']/div/div[4]")
	static WebElement product;
	
	@FindBy(xpath="//div[@class='el-dialog__body']/div/div[5]")
	static WebElement bankOffers;
	
	@FindBy(xpath="//div[@class='el-dialog__body']/div/div[6]")
	static WebElement touchPoints;
	
	@FindBy(xpath="//div[@class='el-dialog__body']/div/div[7]")
	static WebElement bonusTouchPoints;

	
	@FindBy(xpath="(//div[@class='el-input el-input--medium el-input--suffix'])[1]")
	static WebElement timeZone;
	
	public static WebElement getDropdownOption(String optionText) {
        return driver.findElement(By.xpath("//span[contains(text(),'" + optionText + "')]"));
	}
        
    @FindBy(xpath="(//input[@placeholder='Input in English language'])[1]")
    static WebElement enterBrandName;
    
    @FindBy(xpath="(//input[@placeholder='Input in Arabic language'])[1]")
    static WebElement enterBrandNameArab;
    
    @FindBy(xpath="(//input[@placeholder='Input in English language'])[2]")
    static WebElement enterBrandName1;
    
    @FindBy(xpath="(//input[@placeholder='Input in Arabic language'])[2]")
    static WebElement enterBrandNameArab1;

    @FindBy(xpath="//div[@class='form-group upbox']")
    static WebElement faceValue;
    
    @FindBy(xpath="(//input[@type='file'])[1]")
    static WebElement file;
    
    @FindBy(xpath="//button[@class='el-button el-button--warning el-button--medium']/span")
    static WebElement save;
    
    @FindBy(xpath="(//p[@data-empty-text='Input in English language'])[1]")
    static WebElement description;
    
    @FindBy(xpath="(//p[@data-empty-text='Input in Arabic language'])[1]")
    static WebElement descriptionArab;
    
    @FindBy(xpath="(//i[@class='el-collapse-item__arrow el-icon-arrow-right'])[1]")
    static WebElement expandVoucherInfo;
    
    @FindBy(xpath="//p[@data-empty-text='Input in English language']")
    static WebElement tandc;
    
    @FindBy(xpath="//p[@data-empty-text='Input in Arabic language']")
    static WebElement tandcArab;
    
    @FindBy(xpath="//span[contains(text(),'Save Draft')]")
    static WebElement saveDraft;
    
    @FindBy(xpath="//span[text()='Save']")
    static WebElement save1;
    
    @FindBy(xpath="(//pre[@class='offerName preCls' and text()='Special Offer'])[1]")
    static WebElement offerName;
    
    @FindBy(xpath="//input[@placeholder='Select Merchant']")
    static WebElement triggerDropdown;
    
    @FindBy(xpath="//span/span[contains(text(),'Select')]")
    static WebElement select;
    
    @FindBy(xpath="(//tr[.//pre[contains(., 'Special Offer')]]//span[contains(text(), 'Edit')])[1]")
    static WebElement edit;
    
    @FindBy(xpath="(//tr[.//pre[contains(., 'Special Offer')]]//span[contains(text(), 'View')])[1]")
    static WebElement view;
    		
    @FindBy(xpath="(//tr[.//pre[contains(., 'Special Offer')]]//span[contains(text(), 'Preview')])[1]")
    static WebElement preview;
    				
    @FindBy(xpath="(//tr[.//pre[contains(., 'Special Offer')]]//span[contains(text(), 'Delete')])[1]")
    static WebElement delete;
    
    @FindBy(xpath="//p[@data-empty-text='Input in English language']")
    static WebElement tandc2;
    
    @FindBy(xpath="//p[@data-empty-text='Input in Arabic language']")
    static WebElement tandcArab2;
    
    @FindBy(xpath="//input[@placeholder='Offer Name']")
    static WebElement searchOfr;
    
    @FindBy(xpath="//input[@placeholder='Expire Before']")
	static WebElement expireBefore;
    
    @FindBy(xpath="//button[@class='el-button el-button--info']/span[contains(text(),'Clear All')]")
    static WebElement clearAll;
    
    @FindBy(xpath="(//span[contains(text(),'Search')])[2]")
    static WebElement serach;
    
	
	public static WebElement createOffer() {
		return createOffer;
	}
		
    public static WebElement fixedOffer() {
			return fixedOffer;
		
	}
    public static WebElement timezone() {
 			return timeZone;
    }

	public static WebElement enterBrandName() {
		return enterBrandName;
	}
	public static WebElement enterBrandNameArab() {
		return enterBrandNameArab;
	}
	public static WebElement enterBrandName1() {
		return enterBrandName1;
	}
	public static WebElement enterBrandNameArab1() {
		return enterBrandNameArab1;
	}
	public static WebElement faceValue() {
		return faceValue;
	}
	public static WebElement file() {
		return file;
	}
	public static WebElement save() {
		return save;
	}
	public static WebElement description() {
		return description;
	}
	public static WebElement descriptionArab() {
		return descriptionArab;
		
	}
	public static WebElement expandVoucherInfo() {
		return expandVoucherInfo;
	}
	
	public static WebElement tandc() {
		return tandc;
	}
	public static WebElement tandcArab() {
		return tandcArab;
	}
	public static WebElement saveDraft() {
		return saveDraft;
	}
	public static WebElement save1() {
		return save1;
	}
	public static WebElement offerName() {
		return offerName;
	}
	public static WebElement triggerDropdown() {
		return triggerDropdown;
	}
	public static WebElement select() {
		return select;
		
	}
	public static WebElement edit() {
		return edit;		
	}
	public static WebElement view() {
		return view;		
	}
	public static WebElement preview() {
		return preview;		
	}
	public static WebElement delete() {
		return delete;		
	}
	
	public static WebElement discount() {
		return discount;
	}
	
	public static WebElement freeformat() {
		return freeformat;
	}
	
	public static WebElement product() {
		return product;
	}
	
	public static WebElement bankOffers() {
		return bankOffers;
	}
	
	public static WebElement touchPoints() {
		return touchPoints;
	}
	
	public static WebElement bonusTouchPoints() {
		return bonusTouchPoints;
	}
	public static WebElement tandc2() {
		return tandc2;
	}
	public static WebElement tandcArab2() {
		return tandcArab2;
	}
	public static WebElement searchOfr() {
		return searchOfr;
	}
	public static WebElement expireBefore() {
		return expireBefore;
	}
	public static WebElement clearAll() {
		return clearAll;
	}
	public static WebElement serach() {
		return serach;
	}

}
