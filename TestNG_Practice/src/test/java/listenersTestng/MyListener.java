package listenersTestng;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {

	//Invoked before running all the test methods belonging to the classes inside the test
	public void onStart(ITestContext context )
	{
			System.out.println("Test execution started ....."+context); //executed only once
	}
	
	//Invoked each time before a test will be invoked
	public void onTestStart(ITestResult result) //before every test method
	{
		System.out.println("Test started..."+result.getName());
	}
	
	//Invoked each time a test succeeds.
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("onTestSuccess: "+result.getName());
	}
	
	//Invoked each time a test fails.
	public void onTestFailure(ITestResult result)
	{
		System.out.println("onTestFailure: "+result.getName());
	}
	
	//Invoked each time a test is skipped.
	public void onTestSkipped(ITestResult result) 
	{
		System.out.println("onTestSkipped: "+result.getName());
	}
	
	public void onFinish(ITestContext Context)
	{
		System.out.println("Test execution finished... ");
	}
}
