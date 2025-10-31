package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import GenericUtllity.SeleniumUtilty;

public class FacebookStaleElementPractice {

	public static void main(String[] args) throws InterruptedException
	{
		SeleniumUtilty sUtil= new SeleniumUtilty();
		
		WebDriver driver = new ChromeDriver();
		
		sUtil.maximizeWindow(driver);
		
		sUtil.implicitsWait(driver, 15);
		
		sUtil.accessToApplication(driver,"https://www.facebook.com/");
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("siddharth@gmail.com");
		
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("siddharth@gmail.com");
		
			

	}

}
