package com.Ecommerce.GenericLib;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseTest implements IAutoConstant {

	
	
	public FileUtility f = new FileUtility();
	public WebDriverUtility w = new WebDriverUtility();
	public ExcelUtility e = new ExcelUtility();
	public WebDriver driver;
	
	@BeforeSuite
	 
	public void connectingServer() {
		
		Reporter.log("server connected successfully", true);
	}
	
	@BeforeTest
	
	public void connectingDatabase() {
		
		Reporter.log("database connected succesffuly", true);
	}

	@BeforeClass
	public void setUp() {
		String browser = f.readDataFromProperty(PROPPATH, BROWSER);
		Reporter.log("yes"+browser+ "launched successfully", true);
		String url = f.readDataFromProperty(PROPPATH, URL);
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
			
		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		case "edge":
			driver = new EdgeDriver();
			break;
			default:
				Reporter.log("invalid Browser");
				}
		
		w.maximizeWindow(driver);
		w.implicitWait(driver, TIMESECONDS);
		w.launch(driver, url);
		
		}
	@AfterClass
	public void tearDown() {
		driver.quit();
		Reporter.log("Browser closed successfully", true );
			
	}
	
	@AfterTest
	public void closingDataBase() {
		Reporter.log("database closed successfully", true);
	}
	@AfterSuite
	public void closingServer() {
		Reporter.log("server closed succssfully", true);
		
	}
}
