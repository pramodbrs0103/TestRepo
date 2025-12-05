package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CustomersPage {
	
	public static WebDriver driver;
	
	public CustomersPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//span[text()='Customers']")
	static WebElement Customer;
	
	@FindBy(xpath="//button[@class='el-button customerlistBtn el-button--warning']")
	static WebElement Upload;
	
	@FindBy(xpath="//input[@type='file']")
	static WebElement filePath;
	
	@FindBy(xpath="//html/body/div[1]/div/div[1]/main/div/div/main/div[5]/div/div[3]/div/div[2]/button/span")
	static WebElement UploadFile;
	
	@FindBy(xpath="//div[@class='uploadDetails']//h3")
	static WebElement uploadMsg;
		
	@FindBy(xpath="//*[@id=\"customer-summary\"]/main/div[5]/div/div[2]/div/div/div[2]/button/span")
	static WebElement sendOfferBtn;
	
	@FindBy(xpath="//input[contains(@placeholder,'Name or Keyword')]")
	static WebElement searchOfferName;
	
	@FindBy(xpath="//input[contains(@placeholder,'Merchant Name')]")
	static WebElement Merchant;

	@FindBy(xpath="//span[contains(text(),'Search')]")
	static WebElement searchBtn;
	
	@FindBy(xpath="//button[contains(@class, 'el-button--primary') and .//span[text()='Search']]")
	static WebElement searchBtn2;
	
	@FindBy(xpath="//span[contains(text(),'Next >')]")
	static WebElement nextBtn;
	
	@FindBy(xpath="//span[contains(text(),'Confirm >')]")
	static WebElement cnftBtn;
	
	@FindBy(xpath="//span[contains(text(),'Yes')]")
	static WebElement yesBtn;

	@FindBy(xpath="//div[@class='el-card__body']")
	static WebElement selectedOffer;
	
	@FindBy(xpath="//span[contains(text(),'OK')]")
	static WebElement okBtn;
	
	@FindBy(xpath="//div[contains(text(),' Track Jobs')]")
	static WebElement trackJob;
	
	@FindBy(xpath="//*[@id=\"track-summary\"]/main/div[1]/div[2]/div[4]/div[2]/table/tbody/tr[1]/td[1]/div/div/div/div[2]/span")
	static WebElement viewJob;
	
	@FindBy(xpath="//p[text()='Now']")
	static WebElement triggerType;
	
	@FindBy(xpath="//*[@id=\"detail-summary\"]/main/div[1]/div[1]/div[2]/div[2]/div/div[2]/span")
	static WebElement offerName;
	
	@FindBy(xpath="//*[@id=\"customer-summary\"]/main/div[5]/div/div[2]/div/form/div/div[2]/div/div/div/input")
	static WebElement offerDropdwon;
	
	@FindBy(xpath="//div[@id='scroll-container'][1]//div[@class='el-card__body']")
	static WebElement firstOffer;
	
	@FindBy(xpath="//span[contains(text(),'None(send now)')]")
	static WebElement firstTrigger;

	@FindBy(xpath="//span[contains(text(),'A fixed date and time')]")
	static WebElement secondTrigger;
	
	@FindBy(xpath="//span[contains(text(),'Each Customer's Birthday')]")
	static WebElement thirdTrigger;
	
	@FindBy(xpath="//input[contains(@placeholder,'From')]")
	static WebElement calender;
	
	@FindBy(xpath="//input[contains(@placeholder,'Start Date')]")
	static WebElement fromDate;
	
	@FindBy(xpath="//input[contains(@placeholder,'End Date')]")
	static WebElement toDate;
	
	@FindBy(css = "i.el-input__icon.el-range__icon")
    private static WebElement okButton;

	//@FindBy(xpath="//input[@placeholder='All']")
	@FindBy(xpath="(//input[@placeholder='All'])[1]")
	static WebElement fltrTrigger;
	
	@FindBy(xpath="(//input[@placeholder='All'])[2]")
	static WebElement Status;
	
	@FindBy(xpath="//*[@id=\"track-summary\"]/main/div[1]/div[2]/div[3]/table/tbody/tr[1]/td[7]/div/div")

	static WebElement dashStatus;
			
	
	@FindBy(xpath="//input[contains(@placeholder,'Customer ID')]")
	static WebElement searchCustomer;
	//button[span/i[@class='el-icon-search']]
	
	@FindBy(xpath="//div[@class='el-table__fixed-body-wrapper']//span[text()='View']")
	static WebElement viewCustomer;
	
	@FindBy(xpath="//div[@class='el-table__fixed-body-wrapper']//span[text()='Edit']")
	static WebElement editCustomer;
	
	@FindBy(xpath="//span[text()='Delete']")
	static WebElement deleteCustomer;
	
	@FindBy(xpath="//span[contains (text(),'Clear All')]")
	static WebElement ClearAll;
	
	@FindBy(xpath="//span[text()='Export Report']")
	static WebElement ExportReport;
	
	@FindBy(xpath="//span[contains(text(),'Clear All')]")
	static WebElement clearAll;
	
	@FindBy(xpath="//div[@class='uploadDetails']//h3")
	static WebElement uploadMesg;
	
	@FindBy(xpath="//td/div/div[contains(text(),'Delivered')]")
	static WebElement statusMsg;
	
	@FindBy(xpath="//div[contains(text(),'MY CHANGED OFFER')]")
	static WebElement offrNameinView;
	
	@FindBy(xpath="//input[@placeholder='First Name']")
	static WebElement fstName;
	
	@FindBy(xpath="//span[text()='1 Day Before']")
	static WebElement onTheDay;
	
	@FindBy(xpath="//div[@class='el-input el-input--suffix']")
	static WebElement day;
	
	@FindBy(xpath="//button[text()='OK']")
	static WebElement clkBtn;
	
	@FindBy(xpath="//div[@class='el-select el-select--medium']//input[@class='el-input__inner']")
	static WebElement triggerDropdown;
	
	@FindBy(xpath="//span[text()='Send Now']")
	static WebElement sendNow;
	
	@FindBy(xpath="//button[@class='el-picker-panel__icon-btn el-icon-arrow-left']")
	static WebElement bckbtn;
  
	@FindBy(xpath="//div[contains(text(),'2024  July')]")
	static WebElement expTxt;

	@FindBy(xpath="//*[@id=\"track-summary\"]/main/div[1]/div[2]/div[4]/div[2]/table/tbody/tr[2]/td[1]/div/div/div/div[2]/span[2]/span")
	static WebElement recall;
	
	@FindBy(xpath="//*[@id=\"track-summary\"]/main/div[1]/div[2]/div[4]/div[2]/table/tbody/tr[1]/td[1]/div/div/div/div[2]/span[1]")
	static WebElement view;

	
	public static WebElement getDropdownOption(String optionText) {
        return driver.findElement(By.xpath("//span[contains(text(),'" + optionText + "')]"));
    }
	public static void clickCalendar() {
		calender.click();
    }

    public static void setFromDate(String date) {
        setDate(fromDate, date);
    }

    public static void setToDate(String date) {
        setDate(toDate, date);
    }

    public static void clickOkButton() {
        okButton.click();
    }
        
    private static void setDate(WebElement dateField, String date) {
        // Use JavaScript to set the date if traditional methods fail
        String jsSetDate = "arguments[0].value = '" + date + "';";
        ((JavascriptExecutor) driver).executeScript(jsSetDate, dateField);
    }
	
	public static WebElement  getCustomers() {
			return Customer;
	}
	public static WebElement getUploadButton() {
		return Upload;
	}
	public static WebElement getFilePath() {
		return filePath;
	}
	public static WebElement clickUpload() {
		return UploadFile;
	}
	public static WebElement getUploadMsg() {
		return uploadMsg;
	}
	public static WebElement sendOfferBtn() {
		return sendOfferBtn;
	}
	public static WebElement searchOffer() {
		return searchOfferName;
	}
	public static WebElement Merchant() {
		return Merchant;
	}
	public static WebElement searchBtn() {
		return searchBtn;
	}
	public static WebElement searchBtn2() {
		return searchBtn2;
	}
	public static WebElement nextBtn() {
		return nextBtn;
	}
	public static WebElement cnfBtn() {
		return cnftBtn;
	}
	public static WebElement yesBtn() {
		return yesBtn;
	}
	public static WebElement selectedOffer() {
		return selectedOffer;
	}
	public static WebElement okBtn() {
		return okBtn;
	}
	public static WebElement trackJob() {
		return trackJob;
	}
	public static WebElement viewJob() {
		return viewJob;
	}
	public static WebElement triggerType() {
		return triggerType;
	}
	public static WebElement offerName() {
		return offerName;
	}
	public static WebElement offerDropdwon() {
		return offerDropdwon;
	}
	public static WebElement firstOffer() {
		return firstOffer;
	}
	public static WebElement firstTrigger() {
		return firstTrigger;
	}
	public static WebElement secondTrigger() {
		return secondTrigger;
	}
	public static WebElement thirdTrigger() {
		return thirdTrigger;
	}
	public static WebElement fromDate() {
		return fromDate;
	}
	public static WebElement toDate() {
		return toDate;
	}
	public static WebElement fltrTrigger() {
		return fltrTrigger;
	}
	public static WebElement calender() {
		return calender;
	}
	public static WebElement Status() {
	return Status;
	}
	public static WebElement searchCustomer() {
		return searchCustomer;
	}
	public static WebElement viewCustomer() {
		return viewCustomer;
	}
	public static WebElement editCustomer() {
		return editCustomer;
	}
	public static WebElement deleteCustomer() {
		return deleteCustomer;
	}
	public static WebElement ExportReport() {
		return ExportReport;
	}
	public static WebElement clearAll() {
		return clearAll;
	}
	public static WebElement uploadMesg() {
		return uploadMesg;
	}
	public static WebElement statusMsg() {
		return statusMsg;
	}
	public static WebElement offrNameinView(){
		return offrNameinView;
	}
	public static WebElement ClearAll() {
		return ClearAll;
	}
	public static WebElement fstName() {
		return fstName;
	}
	public static WebElement onTheDay() {
		return onTheDay;
	}
	public static WebElement day() {
		return day;
	}
	public static WebElement clkBtn() {
		return clkBtn;
	}
	public static WebElement triggerDropdown() {
		return triggerDropdown;
	}
	public static WebElement sendNow() {
		return sendNow;
	}
	public static WebElement bckbtn() {
		return bckbtn;
	}
	public static WebElement expTxt() {
		return expTxt;
	}
	public static WebElement recall() {
		return recall;
	}
	public static WebElement view() {
		return view;
	}
	public static WebElement dashStatus(){
		return dashStatus;
		}
}

