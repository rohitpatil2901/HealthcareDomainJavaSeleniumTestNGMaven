package TestClasses;

import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.LoginPage;
import PageClasses.RegisterPage;
import Utilities.BaseClass;
import Utilities.FetchDataFromProperty;
import Utilities.ListenerImplementation;

@Listeners(ListenerImplementation.class)

public class RegisterTest extends BaseClass {

	@DataProvider(name="registerPatientData")
	public Object [][] dp1(){
		
		return new Object[][] {{"Henry" ,"Johnson" ,"38" ,"New York"},
			{"Tony", "MacMillon", "55", "Brazil"}
			
		};
		
	}
	
	
	
	@Test(priority=1,groups= {"smoke"},dataProvider="registerPatientData",retryAnalyzer=Utilities.RetryAnalyzer.class)
	public  void registerPatient(String Fn, String Ln, String age, String city) throws InterruptedException, IOException {
		
		//LoginTest.executeLoginTest();
		
		LoginTest loginTest = new LoginTest();
		loginTest.executeLoginTest();
		
		
		
		
		Thread.sleep(10000);
		
		addExplicitWait(RegisterPage.AddPationtIcon());
		driver.findElement(RegisterPage.AddPationtIcon()).click();
		
		addExplicitWait(RegisterPage.FirstName());
		driver.findElement(RegisterPage.FirstName()).sendKeys(Fn);
		
		addExplicitWait(RegisterPage.FamilyName());
		driver.findElement(RegisterPage.FamilyName()).sendKeys(Ln);
		
	
		
		addExplicitWait(RegisterPage.MaleRadioButton());
		driver.findElement(RegisterPage.MaleRadioButton()).click();
		
		scrollDown();
		Thread.sleep(2000);
		
		addExplicitWait(RegisterPage.BirthDateKnownNoToggleButton());
		driver.findElement(RegisterPage.BirthDateKnownNoToggleButton()).click();
		
		addExplicitWait(RegisterPage.EstimatedAgeInYears());
		driver.findElement(RegisterPage.EstimatedAgeInYears()).sendKeys(age);
		
		scrollDown();
		scrollDown();
		
		addExplicitWait(RegisterPage.Address1());
		driver.findElement(RegisterPage.Address1()).sendKeys(city);
		
		addExplicitWait(RegisterPage.RegisterPatientButton());
		driver.findElement(RegisterPage.RegisterPatientButton()).click();
		
		addExplicitWait(RegisterPage.ConfirmPationtCreatedAlertMessage());
		String appearedMessage=driver.findElement(RegisterPage.ConfirmPationtCreatedAlertMessage()).getText();
		String confirmMessage="New Patient Created";
		Assert.assertEquals(appearedMessage, confirmMessage, "Patient registered alert message not showing");
		System.out.println("✅ Patient registered alert message is displayed correctly.");
		
		
		Reporter.log(Fn+Ln+" patient registered");
		
		
		
		
		
		
		
		
	} 
}
