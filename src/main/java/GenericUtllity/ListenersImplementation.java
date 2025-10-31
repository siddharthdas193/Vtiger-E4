package GenericUtllity;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener {
	
	ExtentReports reports;
	
	ExtentTest test;
	
	JavaUtility jUtil = new JavaUtility();
	
	String dateTimeStamp =  jUtil.getCalenderDetails("dd-MM-YYYY hh-mm-ss");
	
	@Override
	public void onTestStart(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		System.out.println(methodName+"On Test Start executed");

		Reporter.log(methodName+"On Test Start executed");
		
		//creating a feildin Extent Report with the Test method name
		
		test = reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		System.out.println(methodName+"On Test Success executed");

		Reporter.log(methodName+"On Test Success executed");
		
		//Logging Test method status in Extent when Reports passed
		
		test.log(Status.PASS, methodName+"Successfully executed");

	}

	@Override
	public void onTestFailure(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		System.out.println(methodName+"On test Failure executed");

		Reporter.log(methodName+"On test Failure executed");

		//capturing Screenshot

		JavaUtility jUtil = new JavaUtility();

		String dateTimeStamp = jUtil.getCalenderDetails("dd-MM-YYYY hh-mm-ss");

		String screenshotName =methodName+dateTimeStamp;

		SeleniumUtilty sUtil = new SeleniumUtilty();

		try
		{
			String path = sUtil.captureWebpageScreenshots(BaseClass.sDriver, screenshotName);
			
			test.addScreenCaptureFromPath(path);
			
			
			//sUtil.captureWebpageScreenshots(BaseClass.sDriver,screenshotName);
			
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}



	}

	@Override
	public void onTestSkipped(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		System.out.println(methodName+"on Test Skipped  executed");

		Reporter.log(methodName+"On Test Skipped execution");
    
		 //Logging Test method status in Extent Report when Skipped
		
		test.log(Status.SKIP, methodName+"Skipped");	

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

		System.out.println("onTestFailedButWithinSuccessPercentage");

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
		System.out.println("onTestFailedWithTimeout");

	}

	@Override
	public void onStart(ITestContext context) {

		System.out.println("on Start execution");
		
		//Confirguration of Extent Reports
		
		ExtentSparkReporter reporter =  new ExtentSparkReporter(".\\ExtentReports\\report-"+dateTimeStamp+".html");
		
		reporter.config().setDocumentTitle("Testing Report");
		
		reporter.config().setReportName("VTiger Report");
		
		reporter.config().setTheme(Theme.STANDARD);
		
		//Generate an empty report
		
		reports = new ExtentReports();
		
		reports.attachReporter(reporter);
		
		reports.setSystemInfo("Base URL", "http://localhost:8888/");
		
		reports.setSystemInfo("Base Browser", "Chrome");
		
		reports.setSystemInfo("Base Platform", "Windows");
		
		reports.setSystemInfo("Test Engineer", "Siddharth");
		
	}
	
	

	@Override
	public void onFinish(ITestContext context) {

		System.out.println("On Finish execution");
		
		//Flush out the report
		
		reports.flush();

	}



}
