package GenericUtllity;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelUtility {

private int startCellIndex;

public String getSingleDatafromExcelFile(String SheetName, int rowIndex,int cellIndex) throws Throwable{


	FileInputStream fis =new FileInputStream(IPathUtility.excelPath);
	
	Workbook wb =  WorkbookFactory.create(fis);
	
	Cell c = wb.getSheet(SheetName).getRow(rowIndex).getCell(cellIndex);
	
	DataFormatter df = new DataFormatter();
	
	String value = df.formatCellValue(c);
	
	return value;
}

 public List<String> getMultipleDataFromExcelFile(String sheetName,int startRowIndex,int cellIndex) throws Throwable
 
 {
	 FileInputStream fis = new FileInputStream(IPathUtility.excelPath);
			
	 Workbook wb = WorkbookFactory.create(fis);
	 Sheet sh = wb.getSheet(sheetName);
	 DataFormatter df = new DataFormatter();
	 
	 List<String> a1 = new ArrayList<String>();
	 
	 for(int i= startRowIndex;i<=sh.getLastRowNum(); i++)
	 {
		 try
		 {
			 Row r = sh.getRow(i);
			 
			 for(int j = startCellIndex; j<=r.getLastCellNum();j++)
				 
			 {
				 Cell  c= r.getCell(j);
				 String value = df.formatCellValue(c);
				 
				 a1.add(value);
				 
			 }
		 }
		 catch(NullPointerException e)
		 {

			 }

	 }
	 return a1;
 }
			 
 public void writeDataToExcel(String sheetName, int rowIndex, int cellIndex, String cellValue)

			throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("D:\\Maruti\\Selenium\\Selenium Files\\TestData1.xlsx");

		Workbook wb = WorkbookFactory.create(fis);

		Sheet sh = wb.getSheet(sheetName);

		Row r;

		try {

			r = sh.getRow(rowIndex);

		} catch (Throwable e) {

			r = wb.createSheet(sheetName).createRow(rowIndex);

		}

		try {

			r.createCell(cellIndex).setCellValue(cellValue);

		}catch(Throwable e)

		{

			sh.createRow(rowIndex).createCell(cellIndex).setCellValue(cellValue);

		}

	

		FileOutputStream fos = new FileOutputStream( IPathUtility.excelPath);

		wb.write(fos);



	
		}					 
}
