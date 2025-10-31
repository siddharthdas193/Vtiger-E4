package Practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import GenericUtllity.PropertiesUtility;
import GenericUtllity.SeleniumUtilty;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;
import ObjectRepo.LoginPage;

public class HomePageLogin {

	public static void main(String[] args) throws IOException {
		
    SeleniumUtilty sUtil = new SeleniumUtilty();
		
		PropertiesUtility pUtil = new PropertiesUtility();
		
		String URL = pUtil.getDataFrompropertiesFile("url");
		
		String UN =pUtil.getDataFrompropertiesFile("username");
		
		String PWD= pUtil.getDataFrompropertiesFile("password");
		
		WebDriver driver = new ChromeDriver();
		
		sUtil.maximizeWindow(driver);
		sUtil.implicitsWait(driver, 15);
		
		sUtil.accessToApplication(driver, URL);
		
	 LoginPage lp = new LoginPage(driver);
		
		lp.loginApplication(UN, PWD);
		
		HomePage hPage = new HomePage();

		hPage.clickOnLeadsMenu();

		hPage.clickOnOrganizationMenu();

		hPage.signOutOperation(driver);
		
		LeadsPage lep = new LeadsPage();
		
		lep.clickOncreateNewLeadIcon();
		
		String lName = eUtil.
		
		
		
		
		
		
		
		
		

	}

}
