package TestCaseRepo;

import org.testng.annotations.Test;

import GenericUtllity.BaseClass;
import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;

public class TC_003 extends BaseClass {
	
	@Test
	
	public void LE_003() throws Throwable
	
	{
		HomePage hp  = new HomePage(driver);
		
		hp.clickOnLeadsMenu();
		
		LeadsPage lep = new LeadsPage(driver);
		
		lep.clickOncreateNewLeadIcon();
		
		String lName = eUtility.getSingleDatafromExcelFile("Leads", 7, 1);
		
		String company = eUtility.getSingleDatafromExcelFile("Leads", 7,2);
		
		String title = eUtility.getSingleDatafromExcelFile("Leads", 7, 3);
		
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		
		cnlp.createNewLead(lName, company, title);
	}
}
