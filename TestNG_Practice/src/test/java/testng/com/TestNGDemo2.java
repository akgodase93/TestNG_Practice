package testng.com;

import org.testng.annotations.Test;

public class TestNGDemo2
{
	@Test(priority=0)
	public void login()
	{
		System.out.println("This is login...");
	}
	
	@Test(priority=-1)
	public void openBrowser()
	{
		System.out.println("This is open browser...");
	}
	
	
	
	@Test(priority=4)
	public void closeBrowser()
	{
		System.out.println("This is close browser...");
	}
	

	@Test(priority=3)
	public void logout()
	{
		System.out.println("This is logout...");
	}
	
}
