package Practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionPractice {
	
	@Test
	
	public void strictLevelSoftAssertion()
	{
		String expectedValue="Ram";
		
		String actualValue = "Rama";
		
		System.out.println("Soft assertion strict level started");
		
		SoftAssert  s  = new SoftAssert();
		
		s.assertEquals(actualValue, expectedValue);
		s.assertTrue(actualValue.contains(expectedValue));
		
		System.out.println("strict level soft assertion finished");
		
		s.assertAll();
	}

@Test

public void containsLevelSoftAssertion()
{
	String expectedValue = "Siddharth";
	
	String actualValue ="Siddharth";
	
	SoftAssert s= new SoftAssert();
	
	System.out.println("soft assertion contains level started");
	
	s.assertEquals(actualValue.contains(expectedValue),true);
	
	System.out.println("soft assertion contains level finished");
	
	s.assertAll();
}

}
