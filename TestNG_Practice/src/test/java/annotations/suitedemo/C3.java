package annotations.suitedemo;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 {

	@Test
	public void c3Test()
	{
		System.out.println("This test method from C3 class");
	}
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("Before Suite...");
	}
	
	@AfterSuite
	public void afterSuites()
	{
		System.out.println("After Suites...");
	}
}
