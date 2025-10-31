package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice {
	
	@Test
	
	public void strictLevelHardAssertion()
	{
		String expectedName= "robin";
		
		String actualName= "robin";
		
		System.out.println("Hard assertion started");
		
		if(actualName .equals(expectedName))
		
		System.out.println("Validation pass");
		
		else
			System.out.println("Validation failed");
		
		Assert.assertEquals(actualName,"Name validation failed");
		
		Assert.assertTrue(actualName.equals(expectedName),"Name validation failed");
		
		System.out.println("Hello");
			
	}			
	  

@Test

public void containsLevelHardAssertion()
{
	String expectedValue ="don";
	
	String actualValue= "London";
	
	System.out.println("Contains Level hard assertion started");
	
	Assert.assertEquals(actualValue.contains(expectedValue),true);
	
	Assert.assertTrue(actualValue.contains(expectedValue));
	
	System.out.println("End");
	
	
}
	
	
}
	
		
	


