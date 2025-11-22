package Utilities;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static WebDriver driver;
	
	//@Parameters("browser")
	@BeforeMethod(alwaysRun=true)
	public void openBrowser() throws IOException {
		
		String browserName=FetchDataFromProperty.readDataFromProperty().getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			driver.get(FetchDataFromProperty.readDataFromProperty().getProperty("url"));
			driver.manage().window().maximize();
			Reporter.log("Application landed on chrome",true);
		}
		
		if(browserName.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			driver.get(FetchDataFromProperty.readDataFromProperty().getProperty("url"));
			driver.manage().window().maximize();
			Reporter.log("Application landed on firefox",true);
		}
		
		if(browserName.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
			
			driver.get(FetchDataFromProperty.readDataFromProperty().getProperty("url"));
			driver.manage().window().maximize();
			Reporter.log("Application landed on edge",true);
		}
		
	}
	
	public  void addImplicitWait() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	}
	
	public  void addExplicitWait(By locator) {
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	}
	
	public  void scrollDown() {
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)", "");
	}
	
	public  String getTheTitle() {
		String title=driver.getTitle();
		return title;
	}
	
	@AfterMethod(alwaysRun=true)
	public void closeBrowser() throws InterruptedException {
		Thread.sleep(3000);
		 
		driver.close();
	}
}
