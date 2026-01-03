package com.Ecommerce.GenericLib;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {

	public void maximizeWindow(WebDriver driver) {
		
		driver.manage().window().maximize();
		
		}
	
	public void implicitWait(WebDriver driver, long Seconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Seconds));
		
		}
	public void launch(WebDriver driver, String url) {
		
		driver.get(url);
	}
}
