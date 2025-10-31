package TestCaseRepo;

import org.testng.annotations.Test;
import GenericUtllity.BaseClass;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationPage;

public class TC_004<CreatingNewOrganizationPage> extends BaseClass {
	
	@Test
	
	public void ORG_001() throws Throwable
	{
	
		HomePage hp = new HomePage(driver);
		
		hp.clickOnOrganizationMenu();
		
		OrganizationPage op = new OrganizationPage(driver);
		
		op.clickOnOrganizationIcon();
		
		String OrgName = eUtility.getSingleDatafromExcelFile("Organization", 1, 1);
		
		String Website = eUtility.getSingleDatafromExcelFile("Organization",1, 2);
		
		String phone= eUtility.getSingleDatafromExcelFile("Organizations", 1, 3);
		
	    int randNum = jUtility.gernerateRandomNumbers(10000);
	    
	    new Createnew
	    
	    cnop.createNewOrganization(orgName+randNum,website,phone);
	    
	    
		
		
		
	
		
		
	}

	
	

}
