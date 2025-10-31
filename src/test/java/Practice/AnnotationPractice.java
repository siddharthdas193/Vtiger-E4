package Practice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class AnnotationPractice {
	
	@BeforeSuite
	
	public void bsConfig()
	{
		System.out.println("Before Suite executed");
		
	}
   
	@AfterSuite
	
	public void asConfig()
	{
		System.out.println("After Suite is executed");
			
	}
	
	@BeforeClass
	
	public void bcConfig()
	{
		System.out.println("Before class is executed");
	}
	
	@AfterClass
	
	public void acConfig()
	{
		System.out.println("After class is executed");
	}
	
	@BeforeMethod
	
	public void bmConfig()
	{
		System.out.println("Before method is executed");
	}
	
	@AfterMethod
	
	public void amConfig()
	{
		System.out.println("After method is executed");
		
	}
	
	@Test
	
	public void m1()
	{
		System.out.println("Test Method 1 is executed");
	}
}


