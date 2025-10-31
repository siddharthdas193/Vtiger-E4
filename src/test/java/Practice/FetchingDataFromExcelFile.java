package Practice;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import GenericUtllity.ExcelUtility;


public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws Throwable {
		
		//FileInputStream fis = new FileInputStream("C:\\Users\\Raghu Das\\OneDrive\\Desktop\\TestData - Copy.xlsx");
		
		//Workbook wb = WorkbookFactory.create(fis);
		//Sheet sh = wb.getSheet("Animal");
		
		//Row r =sh.getRow(4);	
		//Cell c = r.getCell(1);
		//String value = c.getStringCellValue();
		//System.out.println(value);
		
		ExcelUtility eUtil = new ExcelUtility();
		
		String value = eUtil.getSingleDatafromExcelFile("Animal",4,1);
		
		System.out.println(value);
		
		String value1 = eUtil.getSingleDatafromExcelFile("Bird",4,4);
		
		System.out.println(value1);
		
	}

}
