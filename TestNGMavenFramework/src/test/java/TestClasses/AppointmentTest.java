package TestClasses;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.AppointmentPage;
import PageClasses.LoginPage;
import Utilities.BaseClass;
import Utilities.FetchDataFromProperty;
import Utilities.ListenerImplementation;
import Utilities.RetryAnalyzer;

@Listeners(ListenerImplementation.class)
public class AppointmentTest extends BaseClass {
	@Test(priority = 3,groups= {"sanity"}, retryAnalyzer = RetryAnalyzer.class, dependsOnMethods="TestClasses.LoginTest.executeLoginTest")
	public  void appointmentTest() throws InterruptedException, IOException {

		//LoginTest.executeLoginTest();
		
		LoginTest loginTest = new LoginTest();
		loginTest.executeLoginTest();
		
		
		Thread.sleep(4000);
		
		addExplicitWait(AppointmentPage.appointmentsMenu());
		driver.findElement(AppointmentPage.appointmentsMenu()).click();

		addExplicitWait(AppointmentPage.createNewAppointmentButton());
		driver.findElement(AppointmentPage.createNewAppointmentButton()).click();

		Thread.sleep(2000);
		
		addExplicitWait(AppointmentPage.searchPatientByNameTextField());
		driver.findElement(AppointmentPage.searchPatientByNameTextField()).sendKeys("Kate Stark");

		addExplicitWait(AppointmentPage.searchButton());
		driver.findElement(AppointmentPage.searchButton()).click();
		

		addExplicitWait(AppointmentPage.patientNameToClick());
		driver.findElement(AppointmentPage.patientNameToClick()).click();

//		addExplicitWait(AppointmentPage.addButton());
//		driver.findElement(AppointmentPage.addButton()).click();

		
		WebElement location = driver.findElement(AppointmentPage.locationDropdown());
		Select selectLocation = new Select(location);
		selectLocation.selectByVisibleText("Outpatient Clinic");

		WebElement service = driver.findElement(AppointmentPage.serviceDropdown());
		Select selectService = new Select(service);
		selectService.selectByVisibleText("General Medicine service");

		WebElement appointmentSelect = driver.findElement(AppointmentPage.appointMenttypeDropdown());
		Select selectAppointment = new Select(appointmentSelect);
		selectAppointment.selectByVisibleText("Scheduled");
		
		

		addExplicitWait(AppointmentPage.rightSideWindow());

		WebElement elers = driver.findElement(By.xpath("//div[@class='FaP-3CbUrdrC5Wqwl5uMVg==']"));
		Actions actions = new Actions(driver);
		actions.moveToElement(elers).click().sendKeys(Keys.PAGE_DOWN).perform();
		
		addExplicitWait(AppointmentPage.duration());
		driver.findElement(AppointmentPage.duration()).sendKeys("12");
		

		scrollDown();
		
		addExplicitWait(AppointmentPage.saveAndCloseButton());
		driver.findElement(AppointmentPage.saveAndCloseButton()).click();
		
		addExplicitWait(AppointmentPage.appointmentScheduledConfirmationMessage());
		String appearedMessage=driver.findElement(AppointmentPage.appointmentScheduledConfirmationMessage()).getText();
		String actualMessage="Appointment scheduled";
		Assert.assertEquals(actualMessage, appearedMessage, "Appointment not scheduled");
		Reporter.log("Appointment successfully scheduled Confirmation alert visible",true);
	}
}
