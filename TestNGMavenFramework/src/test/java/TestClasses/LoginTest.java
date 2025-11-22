package TestClasses;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.LoginPage;
import Utilities.BaseClass;
import Utilities.FetchDataFromProperty;
import Utilities.ListenerImplementation;

@Listeners(ListenerImplementation.class)
public class LoginTest extends BaseClass {

	@Test(priority=0, groups= {"smoke"}, retryAnalyzer= Utilities.RetryAnalyzer.class)
	public void executeLoginTest() throws IOException {
		
		addExplicitWait(LoginPage.getUserName());
		driver.findElement(LoginPage.getUserName()).sendKeys(FetchDataFromProperty.readDataFromProperty().getProperty("username"));
		addExplicitWait(LoginPage.getContinueButton());
		driver.findElement(LoginPage.getContinueButton()).click();
		
		addExplicitWait(LoginPage.getPassword());
		driver.findElement(LoginPage.getPassword()).sendKeys(FetchDataFromProperty.readDataFromProperty().getProperty("password"));
		addExplicitWait(LoginPage.getLoginButton());
		driver.findElement(LoginPage.getLoginButton()).click();
		addImplicitWait();
		System.out.println(getTheTitle());
		
	}
}
