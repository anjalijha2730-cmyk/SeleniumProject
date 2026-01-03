package DataDrivenFramework;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchDataFromPropertyFile {
	
	static String path = "./src/main/resources/TestData/Data.properties";
	
	public static void main(String[] args) throws IOException {
		
		FileInputStream file = new FileInputStream(path);
		Properties p = new Properties();
		p.load(file);
		String url = p.getProperty("UAT");
		System.out.println(url);
		
		
	}

}
