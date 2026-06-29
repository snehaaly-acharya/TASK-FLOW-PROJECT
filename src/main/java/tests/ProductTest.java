package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataUtils;
import base.BaseTest;
import pages.ProductPage;
import utils.ConfigReader;

public class ProductTest extends BaseTest {
	@Test(groups = "project")
    public void verifyProductCreation()throws InterruptedException {
        ProductPage productPage = new ProductPage(driver);
        String projectName = TestDataUtils.uniqueProjectName();
        String projectDescription = ConfigReader.getProperty("projectDescription");
        String projectduedate = ConfigReader.getProperty("projectduedate");
        productPage.createProject(projectName,projectDescription,projectduedate);
        Assert.assertTrue(productPage.getSuccessMessage().contains("Project created"));
        log.info("Product creation test passed successfully");
    }
}
