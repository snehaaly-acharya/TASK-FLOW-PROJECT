package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataUtils;
import base.BaseTest;
import pages.TaskPage;
import utils.ConfigReader;

public class TaskTest extends BaseTest{

		@Test(dependsOnGroups = {"project"})
	    public void verifyTaskCreation()throws InterruptedException {
	    	TaskPage taskPage = new TaskPage(driver);
	        String taskName = TestDataUtils.uniqueTaskName();
	        String taskDescription = ConfigReader.getProperty("taskDescription");
	        String taskduedate = ConfigReader.getProperty("projectduedate");
	        String taskAssignee = ConfigReader.getProperty("assignee");
	        String projectNamePrefix = ConfigReader.getProperty("projectNamePrefix");
	        taskPage.createTask(taskName,taskDescription,taskduedate,taskAssignee,projectNamePrefix);
	        Assert.assertTrue(taskPage.getSuccessMessage().contains("Task created"));
	        log.info("task creation test passed successfully");
	    }

}
