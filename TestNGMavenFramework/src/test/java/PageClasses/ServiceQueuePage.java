package PageClasses;

import org.openqa.selenium.By;

public class ServiceQueuePage {

	public static By serviceQueue() {
		return By.xpath("//a[ text()='Service queues']");
	}
	
	public static By addPatientToQueue() {
		return By.xpath("//button[@aria-label='Search Patient Button']");
	}
	
	public static By searchPatientTextbox() {
		return By.xpath("//input[@class='cds--search-input' and @data-testid='patientSearchBar']");
	}
	
	public static By searchButton() {
		return By.xpath("//button[@type='submit']");
	}
	
	public static By clickOnPatientName() {
		return By.xpath("//span[text()='Jasper Sarel Akkedis'][1]");
	}
	
	public static By queueLocationDropdown() {
		return By.xpath("//select[@name='queueLocation']");
	}
	
	public static By queueServiceDropdown() {
		return By.xpath("//select[@id='queueService']");
	}
	
	public static By addPatientToQueueButton() {
		return By.xpath("//button[@type='submit' and text()='Add patient to queue']");
	}
	
	public static By addedPatientToQueueConfirmMessage() {
		return By.xpath("//div[text()='Added patient to queue']");
	}
}
