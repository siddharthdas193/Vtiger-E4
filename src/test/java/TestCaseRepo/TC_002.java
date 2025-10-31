package TestCaseRepo;

import org.testng.annotations.Test;

import GenericUtllity.BaseClass;
import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;

public class TC_002 extends BaseClass {
	
 @Test

public void LE_002() throws Throwable
{
	HomePage hp = new HomePage(driver);
	
	hp.clickOnLeadsMenu();
	
	LeadsPage lep = new LeadsPage(driver);
	
	lep.clickOncreateNewLeadIcon();
	
	String lName = eUtility.getSingleDatafromExcelFile("Leads", 4, 1);
	
	String company = eUtility.getSingleDatafromExcelFile("Leads", 4, 2);
	
	String leadsource = eUtility.getSingleDatafromExcelFile("Leads",4,3);
	
	String noofEmployees = eUtility.getSingleDatafromExcelFile("Leads", 4, 4);
	
	String mobile = eUtility.getSingleDatafromExcelFile("Leads", 4, 5);
	
	CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
	
	cnlp.createNewLead(lName, company, leadsource, noofEmployees, mobile);
		
	 
}	


}
