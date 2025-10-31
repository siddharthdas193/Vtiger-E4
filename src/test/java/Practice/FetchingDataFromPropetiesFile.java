package Practice;


import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import GenericUtllity.PropertiesUtility;

public class FetchingDataFromPropetiesFile {

	public static void main(String[] args) throws IOException {
		
		PropertiesUtility PUtil= new PropertiesUtility();
		
		String URL= PUtil.getDataFrompropertiesFile("URL");
		
		WebDriver driver = new ChromeDriver();
		 
		driver.get(URL);
		System.out.println(URL);
	
		
		

	}

}
