package GenericUtllity;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerInplemetation implements IRetryAnalyzer {
	
	int count = 1;
	
	int maxCount = 4;                   //checked manually

	@Override
	public boolean retry(ITestResult result) {

while(count<=maxCount)
	{
	count ++;
	return true;
	}
		return false;
	}
	
	

}
