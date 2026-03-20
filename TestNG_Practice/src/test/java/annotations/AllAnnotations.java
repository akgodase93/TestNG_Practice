package annotations;

import org.testng.annotations.*;

public class AllAnnotations {
	
	@BeforeSuite
	public void beforSuite()
	{
		System.out.println("Before Suite...");
	}
	
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("After Suite...");
	}
	
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("Before Test...");
	}
	
	@AfterTest
	public void afterTest()
	{
		System.out.println("After Test...");
	}
	@BeforeClass
	public void beforClass()
	{
		System.out.println("Before Class...");
	}
	
	@AfterClass
	public void afterClass()
	{
		System.out.println("After Class...");
	}
	
	
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Before method...");
	}
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("After method...");
	}
	
	@Test
	public void test1()
	{
		System.out.println("Test1");
	}
	
	@Test
	public void test2()
	{
		System.out.println("Test2");
	}
}
