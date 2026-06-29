package base;
import java.time.Duration;

import org.apache.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import pages.LoginPage;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.openqa.selenium.WebDriver;

import utils.ConfigReader;

import utils.CredentialUtils;
import utils.DriverFactory;

public class BaseTest {
    protected WebDriver driver;
    protected Logger log = Logger.getLogger(BaseTest.class);

   @BeforeClass
    public void setUp() {
        driver = DriverFactory.getDriver("chrome");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(ConfigReader.getProperty("baseUrl"));
        log.info("Browser launched and navigated to application URL");
        
    }
   @BeforeMethod
   public void login() {
	   String email = CredentialUtils.decode(ConfigReader.getProperty("emailId"));
	   String password = CredentialUtils.decode(ConfigReader.getProperty("password"));
       LoginPage loginPage = new LoginPage(driver);
       loginPage.login(email, password);
   }
   
   @AfterMethod
   public void tearDown() {
       if (driver != null) {
           driver.close();   // closes only the current open window
           System.out.println("INFO: Current browser window closed");
       }
   }
   
    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            log.info("Browser closed");
        }
    }
}
