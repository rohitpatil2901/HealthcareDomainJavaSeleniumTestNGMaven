package TestClasses;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.HomePage;
import PageClasses.LoginPage;
import Utilities.BaseClass;
import Utilities.FetchDataFromProperty;
import Utilities.ListenerImplementation;
import Utilities.RetryAnalyzer;

@Listeners(ListenerImplementation.class)
public class RecordVitals extends BaseClass {
	
	@Test(priority=2, groups= {"sanity"} , retryAnalyzer=RetryAnalyzer.class)
	public  void recordVitals() throws InterruptedException, IOException {
		//LoginTest.executeLoginTest();
		LoginTest loginTest = new LoginTest();
		loginTest.executeLoginTest();
		
		
		
		Thread.sleep(4000);
		addExplicitWait(HomePage.clickOnPationtName());
		driver.findElement(HomePage.clickOnPationtName()).click();
		
		addExplicitWait(HomePage.recordVitals());
		driver.findElement(HomePage.recordVitals()).click();
		
		addExplicitWait(HomePage.temprature());
		driver.findElement(HomePage.temprature()).sendKeys("35");
		
		addExplicitWait(HomePage.systolicBloodPressure());
		driver.findElement(HomePage.systolicBloodPressure()).sendKeys("120");
		
		addExplicitWait(HomePage.diastolicBloodpressure());
		driver.findElement(HomePage.diastolicBloodpressure()).sendKeys("80");
		
		addExplicitWait(HomePage.pulse());
		driver.findElement(HomePage.pulse()).sendKeys("97");
		
		addExplicitWait(HomePage.respirationRate());
		driver.findElement(HomePage.respirationRate()).sendKeys("98");
		
		addExplicitWait(HomePage.spO2());
		driver.findElement(HomePage.spO2()).sendKeys("98");
		
		addExplicitWait(HomePage.righPanel());
		WebElement elerp=driver.findElement(By.xpath("//div[@class='-esm-patient-vitals__vitals-biometrics-form__row___A1HYJ cds--row'][1]"));
		
		Actions actions=new Actions(driver);
        actions.moveToElement(elerp).click().sendKeys(Keys.PAGE_DOWN).perform();
		
		scrollDown();
		//scrollDown();
		
		Thread.sleep(2000);
		
//		addExplicitWait(HomePage.notes());
//		driver.findElement(HomePage.notes()).click();
//		driver.findElement(HomePage.notes()).sendKeys("demo notes");
		
		addExplicitWait(HomePage.weight());
		driver.findElement(HomePage.weight()).sendKeys("79");
		
		addExplicitWait(HomePage.height());
		driver.findElement(HomePage.height()).sendKeys("179");
		
		addExplicitWait(HomePage.MUAC());
		driver.findElement(HomePage.MUAC()).sendKeys("183");
		
		addExplicitWait(HomePage.saveAndCloseButton());
		driver.findElement(HomePage.saveAndCloseButton()).click();
		
		addExplicitWait(HomePage.recordSaveConfirmationMessage());
		String appearedMessageSavedVitals=driver.findElement(HomePage.recordSaveConfirmationMessage()).getText();
		String actualMessage="Vitals and Biometrics saved";
		Assert.assertEquals(actualMessage,appearedMessageSavedVitals,"Vitals record saved confirmation not appeared");
		Reporter.log("Vital record saved successfully",true);
		
		
	}
	
}
