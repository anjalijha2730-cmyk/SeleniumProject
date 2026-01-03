package com.Ecommerce.LoginFunctionality;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Ecommerce.GenericLib.BaseTest;
import com.Ecommerce.GenericLib.IAutoConstant;
import com.Ecommerce.ObjectRepository.LoginPage;
import com.Ecommerce.ObjectRepository.landingPage;

public class LoginTest extends BaseTest{
	
	
	@DataProvider(name = "demo")
	public Object[][] loginData() throws IOException
	{
		return e.readAllData(EXCELPATH, LOGINSHEET);
	}
	
	@Test(dataProvider = "demo")
	public void login(String username,String password)
	{
		landingPage lp = new landingPage(driver);
		lp.getLoginLink().click();
		
		LoginPage ll = new LoginPage(driver);
		ll.loginFunctionality(username, password);
	}
	
	
	
	
	

	
	
}

