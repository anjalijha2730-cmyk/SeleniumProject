package com.Ecommerce.RegisterFunctionality;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Ecommerce.GenericLib.BaseTest;
import com.Ecommerce.ObjectRepository.RegisterPage;
import com.Ecommerce.ObjectRepository.landingPage;

public class RegisterTest4 extends BaseTest{

	@DataProvider(name = "RegisterData")
	public Object[][] registerData() throws IOException {

		return e.readAllData(EXCELPATH, MULTIPLEDATA);
	}

	@Test(dataProvider = "RegisterData")
	public void register(String firstName, String lastName, String email, String password)
			 {

		landingPage lp = new landingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp = new RegisterPage(driver);
		rp.automateRegisterFunctionality(firstName, lastName, email, password);
		lp.getLogoutLink().click();

	}

	
	
	
}
