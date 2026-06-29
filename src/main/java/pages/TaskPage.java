package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TaskPage {
    private WebDriver driver;
    private By projectsLink = By.linkText("Projects");
   // private By projectCard = By.xpath("//h3[normalize-space()='Task Flow']");
    private By titleInput = By.xpath("//label[normalize-space()='Title']/following-sibling::input");
    private By tileDescription=By.xpath("//label[text()='Description']/following-sibling::textarea");
    private By assigneeDropdown = By.xpath("//label[text()='Assignee']/following-sibling::button");
    private By createButton = By.xpath("//button[contains(@class,'inline-flex') and text()='Create']");
    private By toastMessage = By.xpath("//li[@data-type='success' and contains(.,'Task created')]");
    private By dueDateInput = By.cssSelector("input[type='date']");
    private By addTaskButton = By.xpath("//button[contains(text(),'Add task')]");
    private By assigneeItem =By.xpath("//div[@role='option' and normalize-space()='Sneha Acharya']");


    public TaskPage(WebDriver driver) {
        this.driver = driver;
    }
   
    private By getProjectCardByName(String projectNamePrefix) {
        return By.xpath("//h3[contains(normalize-space(),'" + projectNamePrefix + "')]");
    }


    public void createTask(String name, String description, String date, String assignee, String projectNamePrefix)throws InterruptedException
    {
    	driver.findElement(projectsLink).click();
    	WebElement projectElement = driver.findElement(getProjectCardByName(projectNamePrefix));
    	Actions actions = new Actions(driver);
    	actions.moveToElement(projectElement).click().perform();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.visibilityOfElementLocated(
    			addTaskButton)).click();;
        driver.findElement(titleInput).sendKeys(name);
        driver.findElement(tileDescription).sendKeys(description);
        WebElement dateInput =driver.findElement(dueDateInput);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value=arguments[1];", dateInput,date);
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(assigneeDropdown));
        dropdown.click();

     // Wait for option list to appear and select one
     WebElement option = wait.until(ExpectedConditions.elementToBeClickable(assigneeItem));
     option.click();
     driver.findElement(createButton).click();
        
    }

    public String getSuccessMessage() {
        	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        	WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(
        			toastMessage));
        return toast.getText();
    }
}
