package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(xpath="//input[@name='user_name']")
	private WebElement usernameTextFeild;
	
	@FindBy(xpath= "//input[@name='user_password']")
			
	private WebElement passwordTextFeild;
	
	@FindBy(xpath= "//input[@id='submitButton']")
	
	private WebElement loginButton;
	
	public LoginPage(WebDriver driver)
	{
	 PageFactory.initElements(driver, this);
	 
	}

	public WebElement getUsernameTextFeild() {
		return usernameTextFeild;
	}

	public WebElement getPasswordTextFeild() {
		return passwordTextFeild;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	public void loginApplication(String UN, String PWD)
	
	{
		getUsernameTextFeild().sendKeys(UN);
		
		getPasswordTextFeild().sendKeys(PWD);
		
		getLoginButton().click();
	}
	

}
