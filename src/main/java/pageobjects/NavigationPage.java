package pageobjects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class NavigationPage {

	public WebDriver driver;

	public NavigationPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	@FindBy(xpath="(//span[contains(text(),'Offers')])[1]")
	WebElement Offers;
	
	
	@FindBy(xpath="//span[text()='Customers']")
	WebElement Customers;
	
	@FindBy(xpath="(//span[contains(text(),'Web Portals')])[1]")
	WebElement WebPortal;
	

	  
	  public WebElement getCustomers() {
			return Customers;
		}
	  public  WebElement getOffers() {
			return Offers;
		}
	  public  WebElement getWebPortal() {
			return WebPortal;
		}
	
	 
}

