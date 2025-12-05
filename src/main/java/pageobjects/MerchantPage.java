package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MerchantPage {

			public static WebDriver driver;
			
			public MerchantPage(WebDriver driver) {
				this.driver=driver;
				PageFactory.initElements(driver, this);
			}

			@FindBy(xpath="//span[text()='Merchants']")
			static WebElement Merchants;
			
			@FindBy(xpath="//span[contains(text(),'Create Merchant')]")
			static WebElement createMerchant;
			
			@FindBy(xpath="//input[@placeholder='Login Account (Email)']")
			static WebElement enterEmail;
			
			@FindBy(xpath="(//input[@type='file'])[1]")
			static WebElement file;
			
			@FindBy(xpath="(//input[@type='file'])[2]")
			static WebElement file2;
			
			@FindBy(xpath="//div/div[2]/button/span")
			static WebElement save;
			
			@FindBy(xpath="(//input[@placeholder='Input in English language'])[1]")
			static WebElement legalName;
			
			@FindBy(xpath="(//input[@placeholder='Input in English language'])[2]")
			static WebElement shortName;
			
			@FindBy(xpath="(//input[@placeholder='Input in Arabic language'])[1]")
			static WebElement legalNameArab;

			@FindBy(xpath="(//input[@placeholder='Input in Arabic language'])[2]")
			static WebElement shortNameArab;
			
			@FindBy(xpath="(//textarea[@placeholder='Input in English language'])[1]")
			static WebElement description;
			
			@FindBy(xpath="(//textarea[@placeholder='Input in Arabic language'])[1]")
			static WebElement descriptionArab;
			
			@FindBy(xpath="(//textarea[@placeholder='Input in English language'])[2]")
			static WebElement address;
			
			@FindBy(xpath="(//textarea[@placeholder='Input in Arabic language'])[2]")
			static WebElement addressArab;
			
			@FindBy(xpath="//input[@placeholder='Group Name']")
			static WebElement grpName;
			
			@FindBy(xpath="//input[@placeholder='Contact']")
			static WebElement contact;
			
			@FindBy(xpath="//input[@placeholder='Phone']")
			static WebElement phone;
			
			@FindBy(xpath="//input[@placeholder='Email']")
			static WebElement email;
			
			@FindBy(xpath="//input[@placeholder='Website']")
			static WebElement web;
			
			@FindBy(xpath="//button[contains(@class, 'el-button') and contains(., 'OK')]")
			static WebElement ok;
			
			@FindBy(xpath="//div[@class='save-btn']/button[2]/span/span[text()='Save']")
			static WebElement save1;
			
			@FindBy(xpath="//div[@class='save-btn']/button[1]/span[text()='Cancel']")
			static WebElement cancel;

			
			@FindBy(xpath="(//span[contains(text(), 'Edit')])[2]")
			static WebElement edit;
			
			@FindBy(xpath="//input[@placeholder='Subvention']")
			static WebElement subEnv;
			
			@FindBy(xpath="//input[@placeholder='Handling Staff']")
			static WebElement handStaff;
			
			@FindBy(xpath="//input[@placeholder='Merchant Name']")
			static WebElement merchantName;
			
			@FindBy(xpath="//div[@class='el-form-item__content']/button[2]/span")
			static WebElement search;
			
			@FindBy(xpath="//div[@class='el-form-item__content']/button[1]/span")
			static WebElement clear;
			
			@FindBy(xpath="(//pre[@class='nameBox preCls' and text()='Test Company2'])[1]")
			static WebElement merchName;
			
			@FindBy(xpath="(//div/span[text()='View'])[1]")
			static WebElement view;
			
			@FindBy(xpath="//input[@placeholder='Merchant ID']")
			static WebElement merchantId;
			
			@FindBy(xpath="(//div[contains(text(), '20881739179717')])[1]")
			static WebElement merchantId1;
			
			@FindBy(xpath="(//div[contains(text(), 'Air Ticket')])[1]")
			static WebElement category;

			@FindBy(xpath="(//div[contains(text(), 'Active')])[1]")
			static WebElement status;
			
			@FindBy(xpath="//input[@placeholder='Expire Before']")
			static WebElement expireBefore;
			

			
		
			public static WebElement getDropdownOption(String optionText) {
		        return driver.findElement(By.xpath("//span[contains(text(),'" + optionText + "')]"));
			}
			
			
			public static WebElement getMerchants() {
				return Merchants;
			}
				
			public static WebElement createMerchant() {
				return createMerchant;
				
			}
			public static WebElement enterEmail() {
				return enterEmail;
				
			}
			public static WebElement file() {
				return file;
			}
			public static WebElement file2() {
				return file2;
			}
			public static WebElement save() {
				return save;
			}
			public static WebElement legalName() {
				return legalName;
			}
			public static WebElement legalNameArab() {
				return legalNameArab;
			}
			public static WebElement shortName() {
				return shortName;
			}
			public static WebElement shortNameArab() {
				return shortNameArab;
			}
			public static WebElement description() {
				return description;
			}
			public static WebElement descriptionArab() {
				return descriptionArab;
			}
			public static WebElement address() {
				return address;
			}
			public static WebElement addressArab() {
				return addressArab;
			}
			public static WebElement grpName() {
				return grpName;
			}
			public static WebElement contact() {
				return contact;
			}
			public static WebElement phone() {
				return phone;
			}
			public static WebElement email() {
				return email;
			}
			public static WebElement web() {
				return web;
			}
			public static WebElement ok() {
				return ok;
			}
			public static WebElement save1() {
				return save1;
			}
			public static WebElement edit() {
				return edit;
			}
			public static WebElement subEnv() {
				return subEnv;
			}
			public static WebElement handStaff() {
				return handStaff;
			}
			public static WebElement cancel() {
				return cancel;
			}
			public static WebElement merchantName() {
				return merchantName;
			}
			public static WebElement search() {
				return search;
			}
			public static WebElement clear() {
				return clear;
			}
			public static WebElement merchName() {
				return merchName;
			}
			public static WebElement view() {
				return view;
			}
			public static WebElement merchantId() {
				return merchantId;
			}
			public static WebElement merchantId1() {
				return merchantId1;
			}
			public static WebElement category() {
				return category;
			}
			public static WebElement status() {
				return status;
			}
			public static WebElement expireBefore() {
				return expireBefore;
			}
}


