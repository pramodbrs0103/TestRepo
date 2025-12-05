package stepDefinition;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.NavigationPage;
import pageobjects.OffersPage;
import resources.BrowserUtils;
import resources.base;

	public class OffersStepDefinition extends base{


		OffersPage reports=new OffersPage(driver);
		NavigationPage Navigation2 = new NavigationPage(driver);


		@Given("User navigate to Offers page")
		public void user_navigate_to_offers_page() throws Throwable {
			Thread.sleep(2000);
			BrowserUtils.clickElement(Navigation2.getOffers());
		
		}

		@When("Click on the Create Offer button")
		public void click_on_the_create_offer_button() throws Throwable {
			
			
			WebElement offer = OffersPage.createOffer();
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", offer);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", offer);
            
		//OffersPage.createOffer().click();
		}
		@When("Select the Fixed-value option")
		public void select_the_fixed_value_option() {
			OffersPage.fixedOffer().click();
		
		}
		@When("Select the Discount option")
		public void select_the_discount_option() {
			OffersPage.discount().click();
		}

		@When("Select the freeformat option")
		public void select_the_freeformat_option() {
		   OffersPage.freeformat().click();
		}

		@When("Select the product option")
		public void select_the_product_option() {
		   OffersPage.product().click();
		}

		@When("Select the bankOffers option")
		public void select_the_bank_offers_option() {
		   OffersPage.bankOffers().click();
		}

		@When("Select the TouchPoints option")
		public void select_the_touch_points_option() {
		   OffersPage.touchPoints().click();
		}

		@When("Select the BonusTouchPoints option")
		public void select_the_bonus_touch_points_option() {
		   OffersPage.bonusTouchPoints().click();
		}

		@When("Fill in all required fields for a Fixed-Value Brand Name {string} Display Title {string} Face Value {string}")
		public void fill_in_all_required_fields_for_a_fixed_value_brand_name_display_title_face_value(String string, String string2, String string3) throws Throwable {
    		Thread.sleep(1000);
    		WebElement inputField = OffersPage.enterBrandName();
    	    inputField.sendKeys(string);
    		Thread.sleep(1000);

    	    WebElement inputField2 = OffersPage. enterBrandNameArab();
    	    inputField2.sendKeys(string);
    		Thread.sleep(1000);
    		
    		WebElement inputField3 = OffersPage.enterBrandName1();
    	    inputField3.sendKeys(string2);
    		Thread.sleep(1000);
     		
     		WebElement inputField4 = OffersPage.enterBrandNameArab1();
     	    inputField4.sendKeys(string2);
     		Thread.sleep(2000);
     		
     		WebElement inputElement = driver.findElement(By.xpath("(//div[contains(@class, 'faceBox')]//input)[1]"));
     		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", inputElement);
     		inputElement.sendKeys(string3);

     		String enteredValue = inputElement.getAttribute("value");
     		System.out.println("Entered Value: " + enteredValue);
 		}

		@When("Fill in all required fields for a Fixed-Value Brand Name {string} Display Title {string}")
		public void fill_in_all_required_fields_for_a_fixed_value_brand_name_display_title(String string, String string2) throws Throwable {
			Thread.sleep(1000);
    		WebElement inputField = OffersPage.enterBrandName();
    	    inputField.sendKeys(string);
    		Thread.sleep(1000);

    	    WebElement inputField2 = OffersPage. enterBrandNameArab();
    	    inputField2.sendKeys(string);
    		Thread.sleep(1000);
    		
    		WebElement inputField3 = OffersPage.enterBrandName1();
    	    inputField3.sendKeys(string2);
    		Thread.sleep(1000);
     		
     		WebElement inputField4 = OffersPage.enterBrandNameArab1();
     	    inputField4.sendKeys(string2);
     		Thread.sleep(2000);
		    
		}

		@When("Upload the Brand Logo")
		public void upload_the() throws Throwable {
			
			WebElement fileInput = OffersPage.file();
			String filePath = System.getProperty("user.dir") + "/target/people.png";
			BrowserUtils.uploadFile(fileInput, filePath);
			Thread.sleep(1000);
			OffersPage.save().click();
		    
		}
		@When("Description as {string}")
		public void description_as(String string) throws Throwable {
			WebElement inputFieldDescription = OffersPage.description();
			inputFieldDescription.sendKeys(string);
    		Thread.sleep(1000);
    		
    		WebElement inputFieldDescriptionArab = OffersPage.descriptionArab();
    		inputFieldDescriptionArab.sendKeys(string);
    		Thread.sleep(1000);
		}

		@When("Set the voucher code to {string}")
		public void set_the_voucher_code_to(String labelText) throws Throwable {
    		Thread.sleep(2000);
    		OffersPage.expandVoucherInfo().click();
    		Thread.sleep(2000);
    		
    		try {
    	        BrowserUtils.radioButtonSelection(null, labelText);

    	        System.out.println("Voucher code set to: " + labelText);
    	    } catch (Exception e) {
    	        throw new IllegalArgumentException("Failed to set voucher code to: " + labelText, e);
    	    }
		}
		@When("Select Redemption Info as {string}")
		public void select_merchant_from_redemption_info(String labelText) throws Throwable {
			OffersPage.expandVoucherInfo().click();
    		Thread.sleep(1000);
    		
    		try {
    	        BrowserUtils.radioButtonSelection(null, labelText);

    	        System.out.println("Voucher code set to: " + labelText);
    	    } catch (Exception e) {
    	        throw new IllegalArgumentException("Failed to set voucher code to: " + labelText, e);
    	    }
			

		}

		@When("T&C as {string}")
		public void t_c_as(String string) throws Throwable {
    		Thread.sleep(1000);
    		WebElement inputElement = driver.findElement(By.xpath("//div[contains(text(),\"Redemption Info\")]"));
     		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", inputElement);
     		Thread.sleep(1000);
    		
    		WebElement inputFieldtandc = OffersPage.tandc();
    		inputFieldtandc.sendKeys(string);
    		Thread.sleep(1000);
    		
    		WebElement inputFieldtandcArab = OffersPage.tandcArab();
    		inputFieldtandcArab.sendKeys(string);
    		Thread.sleep(2000);

 
		}
		
	/*	@And("Set the valid date range to {string} {string}")
		public void set_the_valid_date_range_to(String startDate, String endDate) throws Throwable {
			
		    WebElement cal = driver.findElement(By.xpath("//div[@class='timebox']"));
		    cal.click();
    		Thread.sleep(1000);
    		  String[] start = startDate.split("/");
    	        String[] end = endDate.split("/");
    	        

    		// Select the start date
           // WebElement startDateElement = driver.findElement(By.xpath("//td[contains(@class, 'available')]//div/span[text()='" + start[2] + "']"));
            WebElement startDateElement = driver.findElement(By.xpath("//td[@class='available']//span[normalize-space(text())='" + start[2] + "']"));
            //WebElement startDateElement = driver.findElement(By.xpath("(//td[contains(@class, 'available')]//div/span[contains(text(),'1')])[1]"));

            startDateElement.click();

            // Select the end date
    		WebElement endDateElement = driver.findElement(By.xpath("//td[contains(@class, 'available')]//span[normalize-space(text())='" + end[2] + "']"));
    		//WebElement endDateElement = driver.findElement(By.xpath("(//td[contains(@class, 'available')]//div/span[contains(text(),'30')])[1]"));

            endDateElement.click();

       

			WebElement ok = driver.findElement(By.xpath("//html/body/div[3]/div[2]/button[2]/span"));
			ok.click();
		    Thread.sleep(1000);
		    
		    
		    
		 
		}*/
		@And("Set the valid date range to {string} {string}")
		public void set_the_valid_date_range_to(String startDate, String endDate) throws Throwable {
    		Thread.sleep(1000);

			WebElement cal = driver.findElement(By.xpath("//img[@alt='icon']"));
		    cal.click();
    		Thread.sleep(1000);
			
			WebElement startDate1 = driver.findElement(By.xpath("//input[@placeholder='Start Date']"));
			startDate1.sendKeys(startDate);
			
			WebElement endDate1 = driver.findElement(By.xpath("//input[@placeholder='End Date']"));
			endDate1.clear();
			endDate1.sendKeys(endDate);
			
			WebElement ok = driver.findElement(By.xpath("(//span[contains(text(), 'OK')])[2]"));
			ok.click();
		    Thread.sleep(1000);
			
		}

		
		@When("Set the valid date range and Time to {string} {string}")
		public void set_the_valid_date_range_and_time_to(String startDate, String endDate) throws InterruptedException {
			WebElement cal = driver.findElement(By.xpath("//div[@class='timebox']"));
		    cal.click();
    		Thread.sleep(1000);
			
			WebElement startDate1 = driver.findElement(By.xpath("//input[@placeholder='Start Date']"));
			startDate1.sendKeys(startDate);
			
			WebElement startTime = driver.findElement(By.xpath("//input[@placeholder='Start Time']"));
			startTime.click();
			
			
			WebElement endDate1 = driver.findElement(By.xpath("//input[@placeholder='End Date']"));
			endDate1.clear();
			endDate1.sendKeys(endDate);
			
			WebElement endTime1 = driver.findElement(By.xpath("//input[@placeholder='End Time']"));
			endTime1.click();
			
			WebElement ok = driver.findElement(By.xpath("//html/body/div[3]/div[2]/button[2]/span"));
			ok.click();
		    Thread.sleep(1000);
		}

	

		@And("save the offer")
		public void save_the_offer() throws Throwable {
			Thread.sleep(2000);
			
			WebElement save = OffersPage.save1();
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", save);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

		}

		@Then("Should see the offer listed under {string}")
		public void should_see_the_offer_listed_under(String string) throws Throwable {
			Thread.sleep(1000);

			WebElement Name = OffersPage.offerName();
			Name.getText();
    		Assert.assertEquals("Status name match!", Name, "Special Offer");

			
		   
		}
		@When("Select Merchant from dropdown {string}")
		public void select_merchant_from_dropdown(String optionText) throws Throwable {
			 BrowserUtils.clickElement(OffersPage.triggerDropdown());
	    		Thread.sleep(2000);
	    		BrowserUtils.selectOptionFromDropdown(OffersPage.getDropdownOption(optionText), optionText);
	    		Thread.sleep(2000);
	    		
	    		BrowserUtils.clickElement(OffersPage.select());
	    		Thread.sleep(2000);

	            WebElement check = driver.findElement(By.xpath("(//span[@class='el-checkbox__input']//input[@type='checkbox'])[1]"));
	            JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("arguments[0].click();", check);

	            WebElement move = driver.findElement(By.xpath("//button[@class='el-button el-button--primary el-transfer__button']"));
	            move.click();
	    		Thread.sleep(1000);

	            WebElement ok = driver.findElement(By.xpath("//span[text()='OK']"));
	            ok.click();
		}

		@Then("Click on Save Draft and verify status is {string}")
		public void click_on_save_draft_and_verify_status_is(String string) throws Throwable {
    		Thread.sleep(3000);
    		OffersPage.saveDraft().click();
    		Thread.sleep(1000);
    		
    		WebElement ofrName = driver.findElement(By.xpath("(//tr[.//pre[contains(text(),'Special Offer')]])[1]"));
    		
    		JavascriptExecutor js = (JavascriptExecutor) driver;
    		js.executeScript("arguments[0].scrollIntoView(true);", ofrName);
    		
    		WebElement statusCell =driver.findElement(By.xpath(".//td[contains(@class, 'el-table_1_column_2')]//span"));
    		
    		// Check if the status text is "Draft"
    		if (statusCell.getText().equals("Draft")) {
    		    System.out.println("The offer status is Draft.");
    		} else {
    		    System.out.println("The offer status is NOT Draft.");
    		}
    		
		}

		@Then("Click on Edit from Offers page")
		public void click_on_edit_from_offers_page() throws Throwable {
    		Thread.sleep(1000);
    		WebElement draftOffer = OffersPage.edit();
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
    		js.executeScript("arguments[0].scrollIntoView(true);", draftOffer);
    		js.executeScript("arguments[0].click();", draftOffer);
    		
    		Thread.sleep(1000);
    		
		}

		@Then("Should see the offer listed under Offers and status should be {string}")
		public void should_see_the_offer_listed_under_offers_and_status_should_be(String string) throws Throwable {
    		Thread.sleep(1000);

			WebElement ofrName = driver.findElement(By.xpath("(//tr[.//pre[contains(text(),'Special Offer')]])[1]"));
    		
    		JavascriptExecutor js = (JavascriptExecutor) driver;
    		js.executeScript("arguments[0].scrollIntoView(true);", ofrName);
    		
    		WebElement statusCell =driver.findElement(By.xpath(".//td[contains(@class, 'el-table_1_column_2')]//span"));
    		
    		// Check if the status text is "Draft"
    		if (statusCell.getText().equals("Unpublished")) {
    		    System.out.println("The offer status is Unpublished.");
    		} else {
    		    System.out.println("The offer status is NOT Unpublished.");
    		}
			
		}

		@Then("Click on View")
		public void click_on_view() {
			WebElement draftOffer = OffersPage.view();
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
    		js.executeScript("arguments[0].scrollIntoView(true);", draftOffer);
    		js.executeScript("arguments[0].click();", draftOffer);
		   
		}

		
		@Then("Click on Preview and copy the link")
		public void click_on_preview_and_copy_the_link() throws Throwable {
			WebElement draftOffer = OffersPage.preview();
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
    		js.executeScript("arguments[0].scrollIntoView(true);", draftOffer);
    		js.executeScript("arguments[0].click();", draftOffer);
    		Thread.sleep(1000);

    		WebElement copy= driver.findElement(By.xpath("//button[@class='el-button el-button--warning']/span[contains(text(),'Copy')]"));
    		copy.click();
    		Thread.sleep(1000);
    		WebElement close= driver.findElement(By.xpath("(//button[@aria-label='Close'])[7]"));
    		close.click();

  		}

		@Then("Click on Delete")
		public void click_on_delete() throws Throwable {
    		Thread.sleep(1000);

			WebElement draftOffer = OffersPage.delete();
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
    		js.executeScript("arguments[0].scrollIntoView(true);", draftOffer);
    		js.executeScript("arguments[0].click();", draftOffer);
    		Thread.sleep(1000);

    		WebElement confirm= driver.findElement(By.xpath("//span[contains(text(),'Confirm')]"));
    		confirm.click();
    		Thread.sleep(2000);

		   
		}
		@When("Enter claim price as {string}")
		public void enter_claim_price_as(String string) throws Throwable {
		    Thread.sleep(5000);
		    
		    WebElement inputElement = driver.findElement(By.xpath("//div[@class='el-input el-input--medium el-input-group el-input-group--append']/input[@class='el-input__inner']"));
		    inputElement.click();  // Ensure the field is focused

		    // Send numeric value
		    inputElement.clear();  // Clear any existing value
		    inputElement.sendKeys("123.45");  // Example input value

		    // 2. Interact with the currency dropdown
		    WebElement currencyInput = driver.findElement(By.xpath("//div[@class='el-input-group__append']//input[@readonly='readonly']"));
		    currencyInput.click();  // Click the currency dropdown

		   
		    // 3. Optional: Verify that the currency is set correctly (checking after selection)
		    String selectedCurrency = currencyInput.getAttribute("value");
		    System.out.println("Selected currency: " + selectedCurrency);
		 }
		@When("T&C as a {string}")
		public void t_c_as_a(String string) throws Throwable {
    		Thread.sleep(1000);
    		WebElement element = OffersPage.tandc2();
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            Thread.sleep(1000); // Allow time for the scrolling animation (optional)
            element.sendKeys(string);
            
    		
    		 Thread.sleep(2000);
    		 WebElement element1 = OffersPage.tandcArab2();
             ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element1);
             Thread.sleep(1000);
             element1.sendKeys(string);

		    
		}
		@When("Enter {string} in the Offer Name field")
		public void enter_in_the_offer_name_field(String string) throws Throwable {
		   OffersPage.searchOfr().clear();
		   Thread.sleep(1000);
		   OffersPage.searchOfr().sendKeys(string);
		}

		@When("Select {string} from the Merchant dropdown")
		public void select_from_the_merchant_dropdown(String string) throws Throwable {
			WebElement dropdownInput = driver.findElement(By.xpath("//div[@class='el-select select-filterable el-select--medium']//input[@class='el-input__inner']"));
            dropdownInput.click();
            
            WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
            																
            option.click();
            Thread.sleep(1000);

		}

		@When("Select {string} from the Area dropdown")
		public void select_from_the_area_dropdown(String string) throws Throwable {
			
			 WebElement dropdownInput = driver.findElement(By.xpath("(//div[@class='el-select el-select--medium']//input[@class='el-input__inner'])[1]"));
	         
			 dropdownInput.click();
			 
	         WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
			 Thread.sleep(1000);

	         JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("arguments[0].scrollIntoView(true);", option);
	         option.click();
			 Thread.sleep(1000);
		}

		@When("Select {string} from the Web Portals dropdown")
		public void select_from_the_web_portals_dropdown(String string) throws Throwable {
			 WebElement dropdownInput = driver.findElement(By.xpath("(//div[@class='el-select el-select--medium']//input[@class='el-input__inner'])[2]"));
	         dropdownInput.click();
	            
	         WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
	         option.click();
			 Thread.sleep(1000);
			

		}

		@When("Select {string} from the Offer Type dropdown")
		public void select_from_the_offer_type_dropdown(String string) throws Throwable {
			WebElement dropdownInput = driver.findElement(By.xpath("(//div[@class='el-select el-select--medium']//input[@class='el-input__inner'])[3]"));
	         dropdownInput.click();
	            
	         WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
	         option.click();
			 Thread.sleep(1000);
		   
		}

		@When("Select {string} from the Status dropdown")
		public void select_from_the_status_dropdown(String string) throws Throwable {
			WebElement dropdownInput = driver.findElement(By.xpath("(//div[@class='el-select el-select--medium']//input[@class='el-input__inner'])[1]"));
	         dropdownInput.click();
	            
	         WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
	         option.click();
			 Thread.sleep(1000);
	
		}

		@When("Set expiry date to {string}")
		public void set_expiry_date_to(String date) throws Throwable {
			JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].value='" + date + "';", OffersPage.expireBefore());
			Thread.sleep(1000);
		}

		@When("Click the Search button")
		public void click_the_search_button() {
			OffersPage.serach().click();
		}

		@When("Click the Clear All button")
		public void click_the_clear_all_button() {
			OffersPage.clearAll().click();
		    
		}

		

	}