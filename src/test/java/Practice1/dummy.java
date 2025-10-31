package Practice1;

import GenericUtllity.ExcelUtility;

public class dummy {
	public static void main(String[] args) throws Throwable {
		ExcelUtility eUtil = new ExcelUtility();
		
		String fName = eUtil.getSingleDatafromExcelFile("Leads", 7, 1);
		
		String lName =  eUtil.getSingleDatafromExcelFile("Leads", 7, 2);
		
		String company = eUtil.getSingleDatafromExcelFile("Leads", 7, 3);
		
		String city = eUtil.getSingleDatafromExcelFile("Leads", 7, 4);
		
		String email = eUtil.getSingleDatafromExcelFile("Leads", 7, 5);
		
		System.out.println(fName);
		System.out.println(lName);
		System.out.println(company);
		System.out.print(email);
	    System.out.println(city);	
	
		
		
	}

}
