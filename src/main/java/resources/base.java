package resources;

import java.io.FileInputStream;
import java.io.IOException;


import java.util.Properties;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class base {

	public static Logger log = LogManager.getLogger();	
	public static WebDriver driver;
	public static Properties prop;
	public static String Username;
	public static String Password;
	
	public static WebDriver initializeDriver() throws IOException {
		
		//Getting the browser name from properties file
		prop= new Properties();
		log.info("looging using log4j2");
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/java/resources/data.properties");
		prop.load(fis);
		String browserName = prop.getProperty("browser");
		Username = prop.getProperty("username");
		Password = prop.getProperty("password");
		System.out.println(browserName);
		
		if (browserName.equals("chrome")) {		
			
			WebDriverManager.chromedriver().clearDriverCache().setup();
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("detach", true);			
			driver= new ChromeDriver(options);
						
		}
		else if (browserName.equals("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver= new FirefoxDriver();
		}
		else if (browserName.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		
		
		
		String applicationURL = prop.getProperty("url");
		driver.get(applicationURL);
		String title = driver.getTitle();
		System.out.println(title);
		return driver;
	}
	
	public static String getusername() {
		return Username;
	}
	public static String getpassword() {
		return Password;
	}
	
	
}
