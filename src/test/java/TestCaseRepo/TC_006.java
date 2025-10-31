package TestCaseRepo;

import org.testng.annotations.Test;

import GenericUtllity.BaseClass;
import ObjectRepo.CreatingNewOrganization;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationPage;

public class TC_006  extends BaseClass {
	

	@Test
	
	public void ORG_003() throws Throwable
	{
		
	HomePage hp = new HomePage(driver);
	
	hp.clickOnOrganizationMenu();
	
	OrganizationPage op =  new OrganizationPage(driver);
	
	op.clickOnOrganizationIcon();
	
	String orgName= eUtility.getSingleDatafromExcelFile("Organization", 7, 1);
	
	String email = eUtility.getSingleDatafromExcelFile("Organization",  7, 2);
	
	String industry = eUtility.getSingleDatafromExcelFile("Organization", 7, 3);
	
	String ownership = eUtility.getSingleDatafromExcelFile("Organization", 7, 4);
	
	String billingCity = eUtility.getSingleDatafromExcelFile("Organization", 7, 5);
	
	String billingState = eUtility.getSingleDatafromExcelFile("Organization", 7, 6);
	
	String billingCountry = eUtility.getSingleDatafromExcelFile("Organization", 7, 7);
	
	int randNum = jUtility.generateRandomNumber(10000);
	
	CreatingNewOrganization cnop = new CreatingNewOrganization(driver);
	
	cnop.createNewOrganization(orgName+randNum, email, industry,ownership,billingCity,billingState,billingCountry);
	
	
		
	}

}
