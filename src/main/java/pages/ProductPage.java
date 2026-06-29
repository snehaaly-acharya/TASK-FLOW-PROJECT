package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
    private WebDriver driver;

    private By projectNameField =  By.xpath("//label[text()='Name']/following-sibling::input");
    private By projectDescriptionField=By.xpath("//label[text()='Description']/following-sibling::textarea");
    private By toastMessage = By.xpath("//div[@data-title and contains(text(),'Project created')]");
    private By projectsLink = By.linkText("Projects");
    private By newProject   = By.xpath("//button[text()=' New project']");
    private By dueDateInput = By.cssSelector("input[type='date']");
    private By createButton = By.xpath("//button[contains(@class,'inline-flex') and text()='Create']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void createProject(String name, String description, String date)throws InterruptedException
    {
    	driver.findElement(projectsLink).click();
    	driver.findElement(newProject).click();
        driver.findElement(projectNameField).sendKeys(name);
        driver.findElement(projectDescriptionField).sendKeys(description);
        WebElement dateInput =driver.findElement(dueDateInput);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value=arguments[1].value;",dateInput,date);
        driver.findElement(createButton).click();
        
    }

    public String getSuccessMessage() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(
    			toastMessage));
    	 return toast.getText();
    	
       
    }
}
