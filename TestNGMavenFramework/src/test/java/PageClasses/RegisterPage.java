package PageClasses;

import org.openqa.selenium.By;

public class RegisterPage  {

	public static By AddPationtIcon(){
		
		return By.xpath("//button[@name='AddPatientIcon']");
	}
	
	
	public static By FirstName() {
		
		return By.xpath("//input[@id='givenName']");
	}
	
	public static By FamilyName() {
		
		return By.xpath("//input[@id='familyName']");
	}
	
	public static By MaleRadioButton() {
		return By.xpath("//label[@for='gender-option-male']");
	}
	
	public static By BirthDateKnownNoToggleButton() {
		return By.xpath("(//span[@class='cds--content-switcher__label' and text()='No'])[2]");
	}
	
	public static By EstimatedAgeInYears() {
		return By.xpath("//input[@id='yearsEstimated']");
	}
	
	public static By Address1() {
		return By.xpath("//input[@id='address1']");
	}
	
	public static By RegisterPatientButton() {
		return By.xpath("//button[normalize-space(text())='Register patient' ]");
	}
	
	public static By ConfirmPationtCreatedAlertMessage() {
		return By.xpath("//div[text()='New Patient Created']");
	}
	
}
