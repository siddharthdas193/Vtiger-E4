package TestCaseRepo;

import org.testng.annotations.Test;

import GenericUtllity.BaseClass;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationPage;

public class TC_005 extends BaseClass {
	
	@Test
	
	public void ORG_002() throws Throwable
	{
		HomePage hp = new HomePage(driver);
		
		hp.clickOnOrganizationMenu();
		
		OrganizationPage op =  new OrganizationPage(driver);
		
		op.clickOnOrganizationIcon();
		
		String orgName = eUtility.getSingleDatafromExcelFile("Organization", 4, 1);
		
		String email= eUtility.getSingleDatafromExcelFile("Organization", 4, 2);
		
		String industry = eUtility.getSingleDatafromExcelFile("Organization", 4, 3);
		
		String ownership = eUtility.getSingleDatafromExcelFile("Organization", 4, 4);
		
		int randNum = jUtility.generateRandomNumber(10000);
		
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		
		cnop.createNewOrganization(orgName+randNum, email,industry,ownership);
			
		
		
	}
	

}
