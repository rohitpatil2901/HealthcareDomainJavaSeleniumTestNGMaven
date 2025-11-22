package PageClasses;

import org.openqa.selenium.By;

public class LoginPage {

	public static By getUserName() {
		return By.xpath("//input[@id='username']");
	}
	
	public static By getContinueButton() {
		return By.xpath("//button[normalize-space()='Continue']");
	}
	
	public static By getPassword() {
		return By.id("password");
	}
	
	public static By getLoginButton() {
		return By.xpath("//button[@type='submit']");
	}
}
