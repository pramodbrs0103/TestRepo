package stepDefinition;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.WebPortalPage;
import resources.BrowserUtils;
import resources.base;

public class WebPortalStepDefinition extends base {

    WebPortalPage marketplace = new WebPortalPage(driver);
    
   
    @When("user navigates to the ADCB web portal page")
    public void user_navigates_to_the_adcb_web_portal_page() throws Throwable {
    	BrowserUtils.clickElement(marketplace.marketplaceTab());
    }


    @Then("user should see the Conventional Website, Islamic Website, and other portals")
    public void user_should_see_all_web_portals() {
        BrowserUtils.verifyElementVisible1(marketplace.conventionalWeb());

    }

  
    @Given("user is on the Conventional Website portal")
    public void user_is_on_the_conventional_website_portal() throws Throwable {
    
    	BrowserUtils.clickElement(marketplace.conventionalWeb());
     
    }


    @When("user selects category")
    public void user_selects_category() throws InterruptedException {
    	
    	WebElement category = marketplace.categoryDropdown();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", category);
        category.click();
        
     	Thread.sleep(1000);
    }

    @When("Click on Add-Offers")
    public void click_on_add_offers() throws InterruptedException {
        BrowserUtils.clickElement(marketplace.addOfferButton());
    }

    @When("enters {string} in Offer Name")
    public void enters_in_offer_name(String offerName) throws InterruptedException {
        BrowserUtils.enterText(marketplace.offerNameField(), offerName);
    }
    
    @When("enter  {string} in Offer Name on Search Status page")
    public void enter_in_offer_name_on_search_status_page(String string) throws Throwable {
    	BrowserUtils.enterText(marketplace.offerNameField1(), string);
    }

    @When("clicks Search")
    public void clicks_search() throws InterruptedException {
        BrowserUtils.clickElement(marketplace.searchButton());
    }
    @When("clicks Search on Search Status page")
    public void clicks_search_on_search_status_page() throws InterruptedException {
        BrowserUtils.clickElement(marketplace.searchButton1());
    }

    @When("Select the offer")
    public void select_the_offer() throws InterruptedException {
        BrowserUtils.clickElement(marketplace.selectFirstOffer());
        Thread.sleep(1000);
    }

    @Then("Click on confirm-adding")
    public void click_on_confirm_adding() throws InterruptedException {
        BrowserUtils.clickElement(marketplace.confirmAddBtn());
    }

    @Then("the matching offers should be displayed")
    public void matching_offers_should_be_displayed() {
        BrowserUtils.verifyElementVisible(marketplace.offerTable());
    }

    @When("select Offer-Type as Fixed Value")
    public void select_offer_type_as_fixed_value() throws InterruptedException {
        BrowserUtils.selectOptionFromDropdown(marketplace.offerTypeDropdown(), "Fixed Value");
        Thread.sleep(1000);
    }
}
