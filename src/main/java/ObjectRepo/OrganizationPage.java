package ObjectRepo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createOrganizationIcon;

	public WebElement getCreateOrganizationIcon() {
		return createOrganizationIcon;
	}
	
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	/**
	 * this method is used to create the new organization 
	 * @param driver
	 */
	public void clickOnOrganizationIcon(WebDriver driver) {
		getCreateOrganizationIcon().click();
	}

	public void clickOnOrganizationIcon() {
		// TODO Auto-generated method stub
		
	}
}
