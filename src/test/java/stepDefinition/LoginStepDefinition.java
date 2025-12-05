package stepDefinition;

import static org.testng.Assert.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageobjects.LoginPage;
import resources.BrowserUtils;
import resources.base;

public class LoginStepDefinition extends base {
	
	LoginPage login=new LoginPage(driver);		
	
	@Given("^Login to the application using username and password$")
    public void Login() throws Throwable {
		
		System.out.println("login");              
        
		BrowserUtils.enterText(login.getUserName(), base.getusername());
        
		BrowserUtils.enterText(login.getPassword(), base.getpassword());
        
		BrowserUtils.clickElement(login.getSignIn());
        
    }	
	@When("^validate if the title is \"([^\"]*)\"$")
    public void validate_if_the_title_is_something( String ExpectedTitle) throws Throwable {
		Thread.sleep(3000);		
		String ActualTitle = driver.getTitle();
		System.out.println(ActualTitle);		
		assertEquals(ActualTitle, ExpectedTitle);
    }	
    
	
 
}
