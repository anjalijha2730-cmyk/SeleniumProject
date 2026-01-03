package DataDrivenFramework;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchDataFromExcel {
	
	static String path = "./src/main/resources/TestData/Book1.xlsx";
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream file = new FileInputStream(path);
		//open the workbook in readable mode
		Workbook book = WorkbookFactory.create(file);
		//get the sheet
		Sheet sheet = book.getSheet("Data");
		//get the row
		Row row = sheet.getRow(1);
		//get the cell
		Cell cell = row.getCell(0);
		//string convert
		String username = cell.getStringCellValue();
		System.out.println(username);
		
		
		
		
		
		
	}

}
