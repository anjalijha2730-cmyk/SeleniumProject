package DataDrivenFramework;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class AutomateFacebook2 {
	
	static String path = "./src/main/resources/TestData/Data.properties";
	static String excelpath = "./src/main/resources/TestData/Book1.xlsx";
	public static void main(String[] args) throws IOException {
		
		String url = FileUtility.readDataFromProperty(path,"QA");
		String username = FileUtility.readDataFromExcel(excelpath, "Data", 1, 0);
		String password = FileUtility.readDataFromExcel(excelpath, "Data", 1, 1);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.name("email")).sendKeys(username);
		driver.findElement(By.name("pass")).sendKeys(password);
		driver.findElement(By.name("login")).click();
		
		
		
		
	}

}
