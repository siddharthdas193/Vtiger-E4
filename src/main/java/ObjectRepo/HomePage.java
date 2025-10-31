package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtllity.SeleniumUtilty;

public class HomePage {
	
	@FindBy(xpath ="*//td[@class='tabUnSelected']/a[text()='Leads']")
	
	private WebElement leadsMenu;
	
	@FindBy(xpath ="*//td[@class='tabUnSelected']/a[text()='Organizations']")
	
	private WebElement OrganizationMenu;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	
	private WebElement accountIcon;
	
	@FindBy(xpath= "//a[text()='Sign Out']")
    
     private  WebElement logoutOption;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		 
	}
	
	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getOrganizationMenu() {
		return OrganizationMenu;
	}

	public WebElement getAccountIcon() {
		return accountIcon;
	}

	public WebElement getLogoutOption() {
		return logoutOption;
	}
	
	public void clickOnLeadsMenu()
	
	{
		getLeadsMenu().click();
	}
	
	public void clickOnOrganizationMenu()
	{
		getOrganizationMenu().click();
	
	}

	
	public void signOutOperation(WebDriver driver)
	{
		SeleniumUtilty sUtil = new SeleniumUtilty();
		
		sUtil.mouseHoveringAction(driver,getAccountIcon());
		
		getLogoutOption().click();
	
		
	}
	

}
