package com.Ecommerce.TestScript;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Ecommerce.GenericLib.BaseTest;

public class EndToEndFlowTest extends BaseTest {
	
	
	@DataProvider(name ="Data")
	public Object[][] loginData() throws IOException
	{
		return e.readAllData(EXCELPATH, LOGINSHEET);
	}
	
	@Test(dataProvider = "Data")
	public void endToEndFlow(String username,String password)
	{
		System.out.println(username+""+password);
	}
	


	

}
