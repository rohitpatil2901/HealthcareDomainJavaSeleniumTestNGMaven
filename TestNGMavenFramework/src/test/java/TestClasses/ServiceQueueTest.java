package TestClasses;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.ServiceQueuePage;
import Utilities.BaseClass;
import Utilities.ListenerImplementation;
import Utilities.RetryAnalyzer;

@Listeners(ListenerImplementation.class)
public class ServiceQueueTest extends BaseClass {
	
	@Test(priority=4,groups= {"sanity"},retryAnalyzer=RetryAnalyzer.class)
	public  void serviceQueueTestCase() throws InterruptedException, IOException {
		
		LoginTest loginTest = new LoginTest();
		loginTest.executeLoginTest();
		
		
		Thread.sleep(4000);
		
		addExplicitWait(ServiceQueuePage.serviceQueue());
		driver.findElement(ServiceQueuePage.serviceQueue()).click();
		
		addExplicitWait(ServiceQueuePage.addPatientToQueue());
		driver.findElement(ServiceQueuePage.addPatientToQueue()).click();
		
		addExplicitWait(ServiceQueuePage.serviceQueue());
		driver.findElement(ServiceQueuePage.serviceQueue()).click();
		
		addExplicitWait(ServiceQueuePage.searchPatientTextbox());
		driver.findElement(ServiceQueuePage.searchPatientTextbox()).sendKeys("Jasper Sarel Akkedis");
		
		addExplicitWait(ServiceQueuePage.searchButton());
		driver.findElement(ServiceQueuePage.searchButton()).click();
		
		addExplicitWait(ServiceQueuePage.clickOnPatientName());
		driver.findElement(ServiceQueuePage.clickOnPatientName()).click();
		
		addExplicitWait(ServiceQueuePage.queueLocationDropdown());
		WebElement queueLocationDrop=driver.findElement(By.xpath("//select[@name='queueLocation']"));
		
		Select selectQueueLocation=new Select(queueLocationDrop);
		selectQueueLocation.selectByVisibleText("Outpatient Clinic");
		
		Thread.sleep(3000);
		addExplicitWait(ServiceQueuePage.queueServiceDropdown());
		WebElement queueServiceDrop=driver.findElement(By.xpath("//select[@id='queueService']"));
		
		Select selectService=new Select(queueServiceDrop);
		selectService.selectByVisibleText("Cardiologi");
		
		
		addExplicitWait(ServiceQueuePage.addPatientToQueueButton());
		driver.findElement(ServiceQueuePage.addPatientToQueueButton()).click();
		
		addExplicitWait(ServiceQueuePage.addedPatientToQueueConfirmMessage());
		String appearedMessageServiceQ=driver.findElement(ServiceQueuePage.addedPatientToQueueConfirmMessage()).getText();
		String actualMessageServiceQ="Added patient to queue";
		
		Assert.assertEquals(appearedMessageServiceQ, actualMessageServiceQ,"patient not added to service queue");
		Reporter.log("Patient successfully added to service queue Success message visible",true);
			
	}

}
