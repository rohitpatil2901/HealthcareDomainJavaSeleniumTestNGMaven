package PageClasses;

import org.openqa.selenium.By;

public class AppointmentPage {

	public static By appointmentsMenu() {
		return By.xpath("//a[normalize-space()='Appointments']");
	}
	
	public static  By addButton() {
		return By.xpath("//button[normalize-space()='Add']");
	}
	
	public static By createNewAppointmentButton() {
		return By.xpath("//button[@aria-label='Search Patient Button']");
	}
	
	public static By searchPatientByNameTextField() {
		return By.xpath("//input[@data-testid='patientSearchBar']");
	}
	
	public static By searchButton() {
		return By.xpath("//button[@type='submit']");
	}
	
	public static By patientNameToClick() {
		return By.xpath("//span[text()='Kate Stark']");
	}
	
	public static By locationDropdown() {
		return By.xpath("//select[@id='location']");
	}
	
	public static By serviceDropdown() {
		return By.xpath("//select[@id='service']");
	}
	
	public static By appointMenttypeDropdown() {
		return By.xpath("//select[@id='appointmentType']");
	}
	
	public static By saveAndCloseButton() {
		return By.xpath("//button[@type='submit']");
	}
	
	public static By rightSideWindow() {
		return By.xpath("//div[@class='FaP-3CbUrdrC5Wqwl5uMVg==']");
	}
	
	public static By duration() {
		return By.xpath("//input[@id='duration']");
	}
	
	public static By appointmentScheduledConfirmationMessage() {
		return By.xpath("//div[text()='Appointment scheduled']");
	}

	
	
	
	
	
	
	
}
