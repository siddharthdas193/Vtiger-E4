package TestCaseRepo;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import GenericUtllity.BaseClass;
import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;

@Listeners(GenericUtllity.ListenersImplementation.class)

public class TC_001 extends BaseClass {
	
	
	
	@Test	
	public void LE_001() throws Throwable
	{
		HomePage hp = new HomePage(driver);
		
		hp.clickOnLeadsMenu();
		
		LeadsPage lep = new LeadsPage(driver);
		
		lep.clickOncreateNewLeadIcon();
		
		Assert.fail();
		
		String fName = eUtility.getSingleDatafromExcelFile("Leads", 1, 1);
		
		String lName =  eUtility.getSingleDatafromExcelFile("Leads", 1, 2);
		
		String company = eUtility.getSingleDatafromExcelFile("Leads", 1, 3);
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		
		cnlp.createNewLead(fName, lName, company);
			
	}
	
	

}
