package ObjectRepo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtllity.SeleniumUtilty;

public class CreatingNewOrganization {
	@FindBy(xpath = "//input[@name='accountname']")
	private WebElement organizationName;

	@FindBy(xpath = "//td[text()='Website ']/following-sibling::td/input[@class='detailedViewTextBox' and not(@id='phone')]")
	private WebElement websiteTF;

	@FindBy(xpath = "//input[@id='phone']")
	private WebElement phoneTF;

	@FindBy(xpath = "//input[@id='email1']")
	private WebElement emailTF;

	@FindBy(xpath = "//select[@name='industry']")
	private WebElement industryDropdown;

	@FindBy(xpath = "//input[@name='ownership']")
	private WebElement ownership;

	@FindBy(xpath = "//input[@name='bill_city']")
	private WebElement billingCity;

	@FindBy(xpath = "//input[@name='bill_state']")
	private WebElement billingState;

	@FindBy(xpath = "//input[@name='bill_country']")
	private WebElement billingCountry;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreatingNewOrganization(WebDriver driver) {
		PageFactory.initElements(driver, this);
		}

	public WebElement getOrganizationName() {
		return organizationName;
	}

	public WebElement getWebsiteTF() {
		return websiteTF;
	}

	public WebElement getPhoneTF() {
		return phoneTF;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}

	public WebElement getOwnership() {
		return ownership;
	}

	public WebElement getBillingCity() {
		return billingCity;
	}

	public WebElement getBillingState() {
		return billingState;
	}

	public WebElement getBillingCountry() {
		return billingCountry;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}
	
	/**
	 * this method used to create new organization
	 * @param orgName
	 * @param website
	 * @param phoneNo
	 */
	public void createNewOrganization(String orgName, String website, String phoneNo) {
		getOrganizationName().sendKeys(orgName);
		getWebsiteTF().sendKeys(website);
		getPhoneTF().sendKeys(phoneNo);
		getSaveButton().click();		
	}
	
	/**
	 *this method used to create new organization
	 * @param orgName
	 * @param email
	 * @param industry
	 * @param ownership
	 */
	public void createNewOrganization(String orgName, String email, String industry, String ownership) {
		getOrganizationName().sendKeys(orgName);
		getEmailTF().sendKeys(email);
		SeleniumUtilty sUtility = new SeleniumUtilty();
		sUtility.selectOptionByValue(getIndustryDropdown(), industry);
		getOwnership().sendKeys(ownership);
		getSaveButton().click();
	}
	
	/**
	 *this method used to create new organization
	 * @param orgName
	 * @param email
	 * @param industry
	 * @param ownership
	 * @param billingCity
	 * @param billingState
	 * @param billingCountry
	 */
	public void createNewOrganization(String orgName, String email, String industry, String ownership, String billingCity, String billingState, String billingCountry) {
		getOrganizationName().sendKeys(orgName);
		getEmailTF().sendKeys(email);
		SeleniumUtilty sUtility = new SeleniumUtilty();
		sUtility.selectOptionByValue(getIndustryDropdown(), industry);
		getOwnership().sendKeys(ownership);
		getBillingCity().sendKeys(billingCity);
		getBillingState().sendKeys(billingState);
		getBillingCountry().sendKeys(billingCountry);
	}
}
	
	
	


