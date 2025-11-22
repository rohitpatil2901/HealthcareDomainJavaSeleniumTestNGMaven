package PageClasses;

import org.openqa.selenium.By;

public class HomePage {

	public static By clickOnPationtName() {
	
		return By.xpath("//a[@aria-label='View patient chart for Kate Stark']");
	}
	
	public static By recordVitals() {
		
		return By.xpath("//button[normalize-space()='Record vitals']");
	}
	
	public static By temprature() {
		return By.xpath("//input[@name='Temperature']");
	}
	
	public static By systolicBloodPressure() {
		return By.xpath("//input[@name='systolic']");
	}
	
	public static By diastolicBloodpressure() {
		return By.xpath("//input[@name='diastolic']");
	}
	
	public static By pulse() {
		return By.xpath("//input[@name='Pulse']");
	}
	
	public static By respirationRate() {
		return By.xpath("//input[@name='Respiration rate']");
	}
	
	public static By spO2() {
		return By.xpath("//input[@name='Oxygen saturation']");
	}
	
	public static By notes() {
		return By.xpath("//input[@name='Notes']");
	}
	
	public static By weight() {
		return By.xpath("//input[@name='Weight']");
	}
	
	public static By height() {
		return By.xpath("//input[@name='Height']");
	}
	
	public static By MUAC() {
		return By.xpath("//input[@name='MUAC']");
	}
	
	public static By saveAndCloseButton() {
		return By.xpath("//button[text()='Save and close']");
	}
	
	public static By recordSaveConfirmationMessage() {
		return By.xpath("//div[text()='Vitals and Biometrics saved']");
	}
	
	public static By righPanel() {
		return By.xpath("//div[@class='-esm-patient-vitals__vitals-biometrics-form__row___A1HYJ cds--row'][1]");
	}
	
	
	
	
	
	
}
