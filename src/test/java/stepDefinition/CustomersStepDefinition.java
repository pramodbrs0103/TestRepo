package stepDefinition;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.CustomersPage;
import resources.BrowserUtils;
import resources.base;

public class CustomersStepDefinition extends base {

	CustomersPage Configurations = new CustomersPage(driver);
	private static String capturedJobTime;
	

	@Given("User navigate to Customer page")
	public void user_navigate_to_customer_page() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.getCustomers());
	}

	@When("User click on the {string} button")
	public void user_click_on_the_button(String string) throws Throwable {
		BrowserUtils.clickElement(CustomersPage.getUploadButton());

	}

	@When("User choose a valid customer list file with CSV format")
	public void user_choose_a_valid_customer_list_file_with_csv_format() throws Throwable {
		WebElement fileInput = CustomersPage.getFilePath();
		String filePath = System.getProperty("user.dir") + "/target/AutomationCustomers.xlsx";
		BrowserUtils.uploadFile(fileInput, filePath);
		Thread.sleep(1000);
	}

	@When("User click Upload")
	public void user_click_upload() throws Throwable {
		WebElement saveImage = CustomersPage.clickUpload();
		saveImage.click();
	}

	@Then("User should see a confirmation message")
	public void user_should_see_a_confirmation_message() {
		// WebElement confirmationMessageElement =
		// driver.findElement(By.xpath("//div[@class='uploadDetails']//h3"));
		WebElement confirmationMessageElement = CustomersPage.uploadMesg();
		String actualMessage = confirmationMessageElement.getText();

		String expectedMessagePattern = "All \\d+ new customers are uploaded successfully";
		Assert.assertTrue(actualMessage.matches(expectedMessagePattern));
	}

	@Then("User click on send offer to wallet")
	public void user_click_on_send_offer_to_wallet() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.sendOfferBtn());
	}

	@Then("send the offer")
	public void send_the_offer() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.cnfBtn());
		Thread.sleep(1000);
		BrowserUtils.clickElement(CustomersPage.yesBtn());
		Thread.sleep(1000);
		BrowserUtils.clickElement(CustomersPage.okBtn());
		Thread.sleep(1000);
	}

	@Then("verify offer in track job")
	public void verify_offer_in_track_job() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.trackJob());
		Thread.sleep(1000);
		// BrowserUtils.clickElement(CustomersPage.viewJob());
	}

	@When("user enters Customer ID in serach box")
	public void user_enters_customer_id_in_serach_box() throws Throwable {
		WebElement cust = CustomersPage.searchCustomer();
		cust.sendKeys("ABCQ9830");
		Thread.sleep(1000);
	}

	@When("click on search button")
	public void click_on_search_button() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.searchBtn());
	}

	@Then("View Customer and offer name and status")
	public void view_customer_and_offer_name_and_status() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.viewCustomer());

		WebElement offerName = CustomersPage.offrNameinView();
		String actualMessage = offerName.getText();
		System.out.println(actualMessage);

		// Verify the offer name
		String expectedMessage = "MY CHANGED OFFER";
		Assert.assertEquals("Offer name does not match!", expectedMessage, actualMessage);
		WebElement status = CustomersPage.statusMsg();
		String actualMessage1 = status.getText();

		// Verify the status
		String expectedMessage1 = "Delivered";
		Assert.assertEquals("Status does not match!", expectedMessage1, actualMessage1);
	}

	@Then("Edit customer as {string}")
	public void edit_customer(String string) throws Throwable {
		BrowserUtils.clickElement(CustomersPage.getCustomers());
		WebElement cust = CustomersPage.searchCustomer();
		cust.sendKeys("ABCQ4851");
		Thread.sleep(5000);
		BrowserUtils.clickElement(CustomersPage.searchBtn());

		BrowserUtils.clickElement(CustomersPage.editCustomer());
		Thread.sleep(5000);
		BrowserUtils.ClearAndEnterText(CustomersPage.fstName(), string);
		Thread.sleep(5000);

	}
	@Then("Delete Customer")
	public void delete_customer() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.getCustomers());
		WebElement cust = CustomersPage.searchCustomer();
		cust.sendKeys("ABCQ9830");
		BrowserUtils.clickElement(CustomersPage.deleteCustomer());

	}
	@Then("user click on export report")
	public void user_click_on_export_report() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.getCustomers());
		BrowserUtils.clickElement(CustomersPage.ExportReport());

	}
	@Then("clear the result by clicking on clear All button")
	public void clear_the_result_by_clicking_on_clear_all_button() throws Throwable {
		BrowserUtils.clickElement(CustomersPage.getCustomers());
		Thread.sleep(1000);
		WebElement cust = CustomersPage.searchCustomer();
		cust.sendKeys("ABCQ9830");
		BrowserUtils.findAndWaitForElement(CustomersPage.ClearAll());

	}

	@Then("select the {string}, {string},{string}")
	public void select_the(String string, String optionText, String string3) throws Throwable {

		BrowserUtils.enterText(CustomersPage.searchOffer(), string);
		Thread.sleep(1000);
		BrowserUtils.clickElement(CustomersPage.offerDropdwon());
		Thread.sleep(1000);
		BrowserUtils.selectOptionFromDropdown(CustomersPage.getDropdownOption(optionText), optionText);

		BrowserUtils.enterText(CustomersPage.Merchant(), string3);
		BrowserUtils.clickElement(CustomersPage.searchBtn2());
		Thread.sleep(1000);

		BrowserUtils.clickElement(CustomersPage.firstOffer());
		BrowserUtils.clickElement(CustomersPage.nextBtn());

	}
	
	@Then("select the trigger {string}")
	public void selectRadioButton(String labelText) {
		WebElement radioButton = null;

		if ("None(send now)".equals(labelText)) {
			BrowserUtils.radioButtonSelection(radioButton, labelText);
		} else if ("A fixed date and time".equals(labelText)) {
			BrowserUtils.radioButtonSelection(radioButton, labelText);

		} else if ("Each Customer's Birthday".equals(labelText)) {
			String xpath = "//label[span[@class='el-radio__label' and contains(text(), \"" + labelText + "\")]]";
			System.out.println("XPath: " + xpath);
			try {
				WebElement radioButton1 = driver.findElement(By.xpath(xpath));
				radioButton1.click();
			} catch (Exception e) {
				throw new IllegalArgumentException("Failed to find and click the radio button with label: " + labelText,
						e);
			}

			WebElement day = CustomersPage.day();
			day.click();

			WebElement onTheDay = CustomersPage.onTheDay();
			onTheDay.click();
		}

	}

	@Then("Enter Job Send Date {string} {string} and Trigger Type {string} and Offer {string} Status {string}")
	public void enter_job_send_date_and_trigger_type_and_offer_status(String fromDate, String toDate, String string3,
		String string4, String string5) throws InterruptedException {
		CustomersPage.clickCalendar();
		
		WebElement inputField = CustomersPage.fromDate();
		//WebElement inputField = driver.findElement(By.xpath("//input[contains(@placeholder,'Start Date')]"));
        inputField.sendKeys("Some text" + Keys.TAB);
		Thread.sleep(1000);

        WebElement btn =CustomersPage.clkBtn();
        btn.click();
        
		//CustomersPage.setFromDate(fromDate);
		CustomersPage.setToDate(toDate);
		Thread.sleep(1000);

		CustomersPage.okBtn();
		Thread.sleep(1000);

		BrowserUtils.clickElement(CustomersPage.fltrTrigger());
		Thread.sleep(1000);

		
		BrowserUtils.selectOptionFromDropdown(CustomersPage.getDropdownOption(string3), string3);
		BrowserUtils.enterText(CustomersPage.searchOffer(), string4);
		BrowserUtils.clickElement(CustomersPage.Status());
		
		BrowserUtils.selectOptionFromDropdown(CustomersPage.getDropdownOption(string5), string5);
		Thread.sleep(1000);
		BrowserUtils.clickElement(CustomersPage.searchBtn());

	}
	
	@Then("Select {string},{string} status from dropdown")
	public void select_status_from_dropdown(String Offer, String Status) throws Throwable {
		BrowserUtils.enterText(CustomersPage.searchOffer(), Offer);
		Thread.sleep(1000);
		BrowserUtils.clickElement(CustomersPage.Status());
		Thread.sleep(1000);
		BrowserUtils.selectOptionFromDropdown(CustomersPage.getDropdownOption(Status), Status);
		Thread.sleep(1000);
		BrowserUtils.clickElement(CustomersPage.searchBtn());
		Thread.sleep(5000);
		
		WebElement time = driver.findElement(By.xpath("//div[@class='el-table__fixed-body-wrapper']/table/tbody/tr[1]/td[1]/div/div/div/div[1]"));
	    capturedJobTime = time.getText().trim();  // Store the captured time
	    System.out.println("Captured Job Time: " + capturedJobTime);
	        
		Thread.sleep(5000);

		CustomersPage.recall().click();
		Thread.sleep(1000);
		CustomersPage.yesBtn().click();
	    
	}
	public static String getCapturedJobTime() {
        return capturedJobTime;
    }

	@Then("Verify {string} status is changed to Recalled")
	public void verify_status_is_changed_to_recalled(String Offer) throws Throwable {
		String jobCreationTime = getCapturedJobTime();
		System.out.println("Verifying recall for Job created at: " + jobCreationTime);
        
		BrowserUtils.enterText(CustomersPage.searchOffer(), Offer);
		Thread.sleep(1000);

		BrowserUtils.clickElement(CustomersPage.searchBtn());

		Thread.sleep(8000);
		WebElement table = driver.findElement(By.xpath("//div[contains(@class, 'el-table__body-wrapper')]"));
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
        js2.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;", table);
		Thread.sleep(2000); 
		
		
		WebElement status1 = driver.findElement(By.xpath("//*[@id='track-summary']/main/div[1]/div[2]/div[3]/table/tbody/tr[1]/td[7]/div/div"));
        Thread.sleep(5000);
        String dynamicText2= status1.getText().trim();
        System.out.println("@@@" +dynamicText2);
        Thread.sleep(8000);
		
		//Assert.assertEquals("Status name does not match!", dynamicText2, "Recalled");

	}
	

	@Then("I should see jobs filtered by {string},{string} {string}, {string} and {string}")
	public void i_should_see_jobs_filtered_by_and(String fromDate, String toDate, String optionText, String Offer, String Status) throws Throwable {
	 
		JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Set the value of the 'From' date field using the placeholder
        js.executeScript("document.querySelector('input[placeholder=\"From\"]').value='" + fromDate + "';");
        
        // Set the value of the 'To' date field using the placeholder
        js.executeScript("document.querySelector('input[placeholder=\"To\"]').value='" + toDate + "';");
        Thread.sleep(1000); 
        
        // Optionally, verify the input fields have the expected values
        WebElement fromInput = driver.findElement(By.xpath("//input[@placeholder='From']"));
        WebElement toInput = driver.findElement(By.xpath("//input[@placeholder='To']"));
    
        String actualFromDate = fromInput.getAttribute("value");
        String actualToDate = toInput.getAttribute("value");
        
        // Print out the values to check if they are correctly set
        System.out.println("From Date: " + actualFromDate); 
        System.out.println("To Date: " + actualToDate);    
		Thread.sleep(1000);

    
	        BrowserUtils.clickElement(CustomersPage.triggerDropdown());
    		Thread.sleep(2000);
    		BrowserUtils.selectOptionFromDropdown(CustomersPage.getDropdownOption(optionText), optionText);
    		Thread.sleep(1000);
    	
    		//Enter offer
    		BrowserUtils.enterText(CustomersPage.searchOffer(), Offer);
    		Thread.sleep(1000);
    		//Select status
    		
    		BrowserUtils.clickElement(CustomersPage.Status());
    	
    		Thread.sleep(1000);
    		BrowserUtils.selectOptionFromDropdown(CustomersPage.getDropdownOption(Status), Status);
    		Thread.sleep(1000);
    		
    		BrowserUtils.clickElement(CustomersPage.searchBtn());
    		Thread.sleep(9000);
    		WebElement table = driver.findElement(By.xpath("//div[contains(@class, 'el-table__body-wrapper')]"));

    		
    		JavascriptExecutor js2 = (JavascriptExecutor) driver;
            js2.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;", table);
    		Thread.sleep(2000); 
    		
            WebElement status1 = driver.findElement(By.xpath("//*[@id='track-summary']/main/div[1]/div[2]/div[3]/table/tbody/tr[1]/td[7]/div/div"));
            Thread.sleep(5000);
            String dynamicText2= status1.getText().trim();
            System.out.println("@@@" +dynamicText2);
            Thread.sleep(8000);
  
    		CustomersPage.view().click();
    		Thread.sleep(1000); 
    		
            WebElement element = driver.findElement(By.xpath("//*[@id='detail-summary']/main/div[1]/div[2]/div[2]/div[3]/table/tbody/tr/td[4]/div/div"));
            String dynamicText = element.getText();
            System.out.println("###" +dynamicText);
            Thread.sleep(1000);
    		//Assert.assertEquals("Status name match!", dynamicText2, dynamicText);
  	 }
			
		




}
        
       