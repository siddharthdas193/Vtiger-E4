package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewLeadPage {

	@FindBy(xpath = "//input[@name='firstname']")

	private WebElement firstnameTextFeild;

	@FindBy(xpath = "//input[@name='lastname']")

	private WebElement lastnameTextFeild;

	@FindBy(xpath = "//input[@name='company']")

	private WebElement companyTextFeild;

	@FindBy(xpath = "//select[@name='leadsource']")

	private WebElement leadsourceDropdown;

	@FindBy(xpath = "//input[@id='noofemployees']")

	private WebElement noofEmployeesTextFeild;

	@FindBy(xpath = "//input[@id='mobile']")

	private WebElement mobileTextFeild;

	@FindBy(xpath = "//input[@id='designation']")

	private WebElement titleTextFeild;

	@FindBy(xpath = "//input[@id='email']")

	private WebElement emailTextFeild;

	@FindBy(xpath = "//input[@id='city']")

	private WebElement cityTextFeild;

	@FindBy(xpath = "//input[@id='state']")

	private WebElement stateTextFeild;

	@FindBy(xpath = "//input[@id='country']")

	private WebElement countryTextFeild;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")

	private WebElement saveButton;

	public CreatingNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	public WebElement getFirstnameTextFeild() {
		return firstnameTextFeild;
	}

	public WebElement getLastnameTextFeild() {
		return lastnameTextFeild;
	}

	public WebElement getCompanyTextFeild() {
		return companyTextFeild;
	}

	public WebElement getLeadsourceDropdown() {
		return leadsourceDropdown;
	}

	public WebElement getNoofEmployeesTextFeild() {
		return noofEmployeesTextFeild;
	}

	public WebElement getMobileTextFeild() {
		return mobileTextFeild;
	}

	public WebElement getTitleTextFeild() {
		return titleTextFeild;
	}

	public WebElement getEmailTextFeild() {
		return emailTextFeild;
	}

	public WebElement getCityTextFeild() {
		return cityTextFeild;
	}

	public WebElement getStateTextFeild() {
		return stateTextFeild;
	}

	public WebElement getCountryTextFeild() {
		return countryTextFeild;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public void createNewLead(String fname, String lName, String company) {
		getFirstnameTextFeild().sendKeys(fname);

		getLastnameTextFeild().sendKeys(lName);

		getCompanyTextFeild().sendKeys(company);

		getSaveButton().click();
	}

	public void createNewLead(String Lname, String company, String leadsource, String noofEmployees, String mobile) {
		getLastnameTextFeild().sendKeys(Lname);

		getCompanyTextFeild().sendKeys(company);

		getLeadsourceDropdown().sendKeys(leadsource);

		getNoofEmployeesTextFeild().sendKeys(noofEmployees);

		getMobileTextFeild().sendKeys(mobile);

		getSaveButton().click();

	}

	public void createNewLead1(String city, String state, String country)

	{
		getCityTextFeild().sendKeys(city);

		getStateTextFeild().sendKeys(state);

		getCountryTextFeild().sendKeys(country);

		getSaveButton().click();

	}
}
