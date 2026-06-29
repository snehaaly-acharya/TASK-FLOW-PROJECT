package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage {
    private WebDriver driver;

    private By emailIdTextBox = By.id("email");
   private By passwordField = By.id("password");
    private By signInButton   = By.xpath("//button[text()=' Sign in']");
    private By welcomeMsg    = By.xpath("//h2[text()='Welcome back']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email, String pass) {
        driver.findElement(emailIdTextBox).sendKeys(email);
        driver.findElement(passwordField).sendKeys(pass);
        driver.findElement(signInButton).click();
    }

    public String getWelcomeMessage() {
        return driver.findElement(welcomeMsg).getText();
    }
}
