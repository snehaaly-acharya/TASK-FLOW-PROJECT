package tests;

import java.time.Duration;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import utils.ConfigReader;
import utils.CredentialUtils;
import utils.DriverFactory;


public class LoginTest {
	private WebDriver driver;
	private Logger log = Logger.getLogger(LoginTest.class);
	@BeforeMethod
    public void setUp() {
		 	driver = DriverFactory.getDriver("chrome");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get(ConfigReader.getProperty("baseUrl"));
	        log.info("Browser launched and navigated to application URL");
    }
	
	 @AfterMethod
	   public void tearDown() {
	       if (driver != null) {
	           driver.close();   // closes only the current open window
	           System.out.println("INFO: Current browser window closed");
	       }
	   }
	 
    @Test
    public void verifyValidLogin() {
        String email = CredentialUtils.decode(ConfigReader.getProperty("emailId"));
 	    String password = CredentialUtils.decode(ConfigReader.getProperty("password"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        Assert.assertEquals(loginPage.getWelcomeMessage(), "Welcome back");
        log.info("Login test passed successfully");
    }
}
