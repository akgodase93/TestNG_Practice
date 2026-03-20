package extentReport;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentReportManager implements ITestListener
{

	public ExtentSparkReporter reporter; //UI of the report
	public ExtentReports report; //common info in each report
	public ExtentTest tests; //test case result entries
	
	//Invoked before running all the test methods belonging to the classes inside the test
	public void onStart(ITestContext context )
	{
			System.out.println("Test execution started ....."+context); //executed only once
			reporter=new ExtentSparkReporter("test-output/ExtentReports/MyExentReport.html");
			reporter.config().setDocumentTitle("Automation Test Report");
			reporter.config().setReportName("Functional Testing");
			reporter.config().setTheme(Theme.STANDARD);
			
			report=new ExtentReports();
			report.attachReporter(reporter);
			
			report.setSystemInfo("Computer Name", "localhost");
			report.setSystemInfo("Environment", "ST/SIT");
			report.setSystemInfo("OS", "Windows");
			report.setSystemInfo("Tester", "AK");
			report.setSystemInfo("browser","Chrome");
			
	}
	
	//Invoked each time before a test will be invoked
	public void onTestStart(ITestResult result) //before every test method
	{
		System.out.println("Test started..."+result.getName());
		tests=report.createTest(result.getName());
	}
	
	//Invoked each time a test succeeds.
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("onTestSuccess: "+result.getName());
		tests.log(Status.PASS, "Test Case PASSED: "+ result.getName());
	}
	
	//Invoked each time a test fails.
	public void onTestFailure(ITestResult result)
	{
		System.out.println("onTestFailure: "+result.getName());
		tests.log(Status.FAIL, "Test Case FAILED: "+result.getName());
		tests.log(Status.FAIL, result.getThrowable());
	}
	
	//Invoked each time a test is skipped.
	public void onTestSkipped(ITestResult result) 
	{
		System.out.println("onTestSkipped: "+result.getName());
		tests.log(Status.SKIP, "Test Case SKIPPED: "+result.getName());
	}
	
	public void onFinish(ITestContext Context)
	{
		System.out.println("Test execution finished... ");
		report.flush();
	}
}
