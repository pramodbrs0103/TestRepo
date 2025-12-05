package stepDefinition;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.MerchantPage;
import pageobjects.NavigationPage;
import resources.BrowserUtils;
import resources.base;

public class MerchantStepDefinition extends base {

		MerchantPage merchant=new MerchantPage(driver);
		NavigationPage Navigation2 = new NavigationPage(driver);

		@Given("I am on the Create Merchant page")
		public void i_am_on_the_create_merchant_page() throws Throwable {
			BrowserUtils.clickElement(MerchantPage.getMerchants());

		}

		@When("Enter {string} in the Login Account field")
		public void enter_in_the_login_account_field(String string) throws Throwable {
		/*	BrowserUtils.clickElement(MerchantPage.createMerchant());
			BrowserUtils.enterText(MerchantPage.enterEmail(),string);
			Thread.sleep(1000);*/
		
			}
			
		@When("Enter Login Account field details")
		public void enter_login_account_field_details() throws Throwable {
			String uniqueName = BrowserUtils.generateUniqueEmail();
				BrowserUtils.clickElement(MerchantPage.createMerchant());	
				WebElement nameTextbox = MerchantPage.enterEmail();
		        nameTextbox.sendKeys(uniqueName);
		        System.out.println(uniqueName);
		        System.out.println("****************"+uniqueName+"******#$%^&*");
		}

		@When("Upload a logo")
		public void upload_a_logo() throws Throwable {
			WebElement fileInput = MerchantPage.file();
			String filePath = System.getProperty("user.dir") + "/target/people.png";
			BrowserUtils.uploadFile(fileInput, filePath);
			Thread.sleep(1000);
			MerchantPage.save().click();

		}
	/*	@When("Enter Company Legal Name")
		public void enter_company_legal_name() throws Throwable {
			String uniqueName = BrowserUtils.generateUniqueName();
			WebElement nameTextbox = MerchantPage.legalName();
	        nameTextbox.sendKeys(uniqueName);
	        System.out.println(uniqueName);
	        System.out.println("****************"+uniqueName+"******#$%^&*");
		   
		}*/
		@When("Enter Company Legal Name")
		public void enter_company_legal_name() throws Throwable {
		    String uniqueName = BrowserUtils.generateUniqueName();
		    WebElement nameTextbox = MerchantPage.legalName();
		    nameTextbox.sendKeys(uniqueName);

		    // Save it in the shared static variable
		    BrowserUtils.generatedCompanyName = uniqueName;

		    System.out.println("Generated Company Name: " + BrowserUtils.generatedCompanyName);
		}

		@When("Enter Arabic Company Legal Name")
		public void enter_arabic_company_legal_name() throws Throwable {
			String uniqueName = BrowserUtils.generateUniqueName();
			WebElement nameTextbox = MerchantPage.legalNameArab();
	        nameTextbox.sendKeys(uniqueName);
	        System.out.println(uniqueName);
	        System.out.println("****************"+uniqueName+"******#$%^&*");
		 
		}

		

		@When("Enter {string} in the Company Legal Name field")
		public void enter_in_the_company_legal_name_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.legalName(),string);
			Thread.sleep(1000);

		}

		@When("Enter {string} in the Arabic Company Legal Name field")
		public void enter_in_the_arabic_company_legal_name_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.legalNameArab(),string);
			Thread.sleep(1000);

		}

		@When("Enter {string} in the Company Short Name field")
		public void enter_in_the_company_short_name_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.shortName(),string);
			Thread.sleep(1000);
	
		}

		@When("Enter {string} in the Arabic Company Short Name field")
		public void enter_in_the_arabic_company_short_name_field(String string) throws InterruptedException {
			BrowserUtils.enterText(MerchantPage.shortNameArab(),string);
			Thread.sleep(1000);
		}

		@When("Enter {string} in the Merchant Description field")
		public void enter_in_the_merchant_description_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.description(),string);
			Thread.sleep(1000);
		   
		}

		@When("Enter {string} in the Arabic Merchant Description field")
		public void enter_in_the_arabic_merchant_description_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.descriptionArab(),string);
			Thread.sleep(1000);
		   
		}

		@When("Enter {string} in the Group Name field")
		public void enter_in_the_group_name_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.grpName(),string);
			Thread.sleep(1000);

		
		}

		@When("Select {string} from the Category dropdown")
		public void select_from_the_category_dropdown(String string) throws Throwable {
			WebElement dropdown = driver.findElement(By.xpath("(//div[@class='el-select'])[1]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", dropdown);
            
            WebElement dropdownInput = driver.findElement(By.xpath("(//div[@class='el-select']//input[@class='el-input__inner'])[1]"));
            js.executeScript("arguments[0].click();", dropdownInput);
			Thread.sleep(1000);

            WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
            option.click();

	
		}

		@When("Select {string} and {string} from the Country & Currency dropdown")
		public void select_and_from_the_country_currency_dropdown(String string, String string2) throws Throwable {
			WebElement dropdown = driver.findElement(By.xpath("(//div[@class='el-select'])[2]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", dropdown);
            
            WebElement dropdownInput = driver.findElement(By.xpath("(//div[@class='el-select']//input[@class='el-input__inner'])[2]"));
            js.executeScript("arguments[0].click();", dropdownInput);
            
            WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
            																
            option.click();

			
			//BrowserUtils.selectOptionFromDropdown(MerchantPage.getDropdownOption(string2), string2);
			Thread.sleep(1000);

		}

		@When("Enter {string} in the Address field")
		public void enter_in_the_address_field(String string) throws Throwable {
			
			BrowserUtils.enterText(MerchantPage.address(),string);
		    
		}

		@When("Enter {string} in the Arabic Address field")
		public void enter_in_the_arabic_address_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.addressArab(),string);

		    
		}

		@When("Enter {string} in the Contact field")
		public void enter_in_the_contact_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.contact(),string);
			
		    
		}

		@When("Enter {string} in the Phone field")
		public void enter_in_the_phone_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.phone(),string);

		   
		}

		@When("Enter {string} in the Email field")
		public void enter_in_the_email_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.email(),string);

		    
		}

		@When("Enter {string} in the Website field")
		public void enter_in_the_website_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.web(),string);

		   
		}

		@When("Upload a legal document")
		public void upload_a_legal_document() throws Throwable {
			
			
				WebElement fileInput = MerchantPage.file2();
				String filePath = System.getProperty("user.dir") + "/target/Extentpdf.pdf";
				BrowserUtils.uploadFile(fileInput, filePath);
				Thread.sleep(2000);
				//MerchantPage.save().click();
		   
		}

		@When("Select a valid date range")
		public void select_a_valid_date_range() throws Throwable {
			
			 WebElement cal =  driver.findElement(By.xpath("//i[@class='el-input__icon el-range__icon el-icon-time']"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", cal);
            
			 cal.click();
			 Thread.sleep(2000);

			 WebElement date1 =  driver.findElement(By.xpath("(//td[contains(@class, 'available')]//div/span[contains(text(),'1')])[1]"));
			 date1.click();
			 Thread.sleep(1000);

			 
			 WebElement date2 =  driver.findElement(By.xpath("(//td[contains(@class, 'available')]//div/span[contains(text(),'30')])[1]"));
			 date2.click();
			 
			 MerchantPage.ok().click();
		}

		

		@When("Click the Save button")
		public void click_the_save_button() {
			
			MerchantPage.save1().click();
		}

		@Then("Click the edit button")
		public void click_the_edit_button() throws Throwable {
			
			 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", MerchantPage.edit());
			 Thread.sleep(2000);

		}

		@Then("Enter {string} in Subvention")
		public void enter_in_subvention(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.subEnv(),string);
			 Thread.sleep(2000);

		}

		@Then("Enter {string} in Handling Staff")
		public void enter_in_handling_staff(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.handStaff(),string);
		}

		@Then("Click on Cancel button")
		public void click_on_cancel_button() {
			MerchantPage.cancel().click();

		    
		}
		
	/*	@When("enter {string} in the Merchant Name field")
		public void enter_in_the_merchant_name_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.merchantName(), string);

		}*/
		
		@When("enter company name in the Merchant Name field")
		public void enter_company_name_in_the_merchant_name_field() {
			WebElement searchBox = MerchantPage.merchantName();
			searchBox.sendKeys(BrowserUtils.generatedCompanyName);
		}

		
		

		@When("click on the Search button")
		public void click_on_the_search_button() throws Throwable {
			MerchantPage.search().click();
			 Thread.sleep(1000);
		}

		@Then("search results should contain {string}")
		public void search_results_should_contain(String string) throws Throwable {
			
			WebElement Name = MerchantPage.merchName();
		    
		    // Scroll to the element
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView(true);", Name);

		    // Fetch text using JavaScript
		    String actualText = (String) js.executeScript("return arguments[0].textContent.trim();", Name);

		    // Debugging output
		    System.out.println("Actual text retrieved via JS: '" + actualText + "'");
		    
		    // Assert the extracted text
		    Assert.assertEquals(string, actualText);
			 Thread.sleep(1000);


		}

		@When("enter {string} in the Merchant ID field")
		public void enter_in_the_merchant_id_field(String string) throws Throwable {
			BrowserUtils.enterText(MerchantPage.merchantId(), string);

		   
		}

		@Then("search results should show Merchant ID {string}")
		public void search_results_should_show_merchant_id(String string) throws Throwable {
			
			WebElement Id = MerchantPage.merchantId1();
			
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView(true);", Id);

		    String actualText = (String) js.executeScript("return arguments[0].textContent.trim();", Id);

		    System.out.println("Actual text retrieved via JS: '" + actualText + "'");
		    
		    Assert.assertEquals(string, actualText);
			Thread.sleep(1000);
	
		}
		
		@Then("search results should show Category {string}")
		public void search_results_should_show_category(String string) throws Throwable {
			WebElement category1 = MerchantPage.category();
			
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView(true);", category1);

		    String actualText = (String) js.executeScript("return arguments[0].textContent.trim();", category1);

		    System.out.println("Actual text retrieved via JS: '" + actualText + "'");
		    
		    Assert.assertEquals(string, actualText);
			Thread.sleep(1000);
			
		   
		}

		@When("select {string} from the Status dropdown")
		public void select_from_the_status_dropdown(String string) throws Throwable {
			WebElement dropdown = driver.findElement(By.xpath("(//div[@class='el-select'])[1]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", dropdown);
            
            WebElement dropdownInput = driver.findElement(By.xpath("(//div[@class='el-select']//input[@class='el-input__inner'])[1]"));
            js.executeScript("arguments[0].click();", dropdownInput);
			Thread.sleep(1000);

            WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
            option.click();
			
		    
		}

		@Then("search results should show Status {string}")
		public void search_results_should_show_status(String string) throws Throwable {
			WebElement status1 = MerchantPage.status();
			
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView(true);", status1);

		    String actualText = (String) js.executeScript("return arguments[0].textContent.trim();", status1);

		    System.out.println("Actual text retrieved via JS: '" + actualText + "'");
		    
		    Assert.assertEquals(string, actualText);
			Thread.sleep(1000);
		}

		@When("enter {string} in the Expire Before field")
		public void enter_in_the_expire_before_field(String date) throws Throwable {
			
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].value='" + date + "';", MerchantPage.expireBefore());
			Thread.sleep(1000);
		}

		@When("click on the Clear All button")
		public void click_on_the_clear_all_button() throws Throwable {
			MerchantPage.clear().click();
			 Thread.sleep(1000);
		
		}		
		@Then("View the Merchant")
		public void view_the_merchant() throws Throwable {
			 Thread.sleep(2000);
			 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", MerchantPage.view());
	    }
		@Given("Select {string} from the Category dropdown1")
		public void select_from_the_category_dropdown1(String string) throws Throwable {
			WebElement dropdown = driver.findElement(By.xpath("(//input[@placeholder='All'])[1]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", dropdown);
            
            WebElement dropdownInput = driver.findElement(By.xpath("(//div[@class='el-input el-input--suffix']//input[@class='el-input__inner'])[3]"));
            js.executeScript("arguments[0].click();", dropdownInput);
			Thread.sleep(1000);

            WebElement option =  driver.findElement(By.xpath("//div[@class='el-select-dropdown__wrap el-scrollbar__wrap el-scrollbar__wrap--hidden-default']//span[text()='" + string + "']"));
            option.click();

		    
		}
		

}