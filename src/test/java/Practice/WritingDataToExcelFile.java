package Practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import GenericUtllity.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//FileInputStream fis = new FileInputStream("C:\\Users\\Raghu Das\\OneDrive\\Desktop\\TestData\\TestData2 - Copy.xlsx");
		
		//Workbook wb = WorkbookFactory.create(fis);
		
		//wb.getSheet("Fish").getRow(2).createCell(3).setCellValue("Octopus");
		
		//FileOutputStream fos = new FileOutputStream("C:\\Users\\Raghu Das\\OneDrive\\Desktop\\TestData\\TestData2 - Copy.xlsx");
		
		//wb.write(fos);
		
		ExcelUtility eUtility = new ExcelUtility();
		eUtility.writeDataToExcel("Animal", 4, 2, "horse");
		
					

	}

}
