package DataDrivenFramework;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

public class WorkingWithExcel {
	
	static String path = "./src/main/resources/TestData/Book1.xlsx";
	
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		String username1 = FileUtility.readDataFromExcel(path,"Data", 1, 0);
		String username2 = FileUtility.readDataFromExcel(path,"Book", 1, 0);
		
	}

}
