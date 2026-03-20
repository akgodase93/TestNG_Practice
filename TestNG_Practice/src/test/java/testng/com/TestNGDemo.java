package testng.com;

import org.testng.annotations.Test;

/*
 * 
1.open browser
2.login
3.logout
 
 */

public class TestNGDemo 
{
	//by default execution order alphabetical 
	//negative no's are accepted in priority
	
	@Test(priority=1)
	public void openBrowser()
	{
		System.out.println("This is open browser...");
	}
	
	@Test(priority=2)
	public void login()
	{
		System.out.println("This is login...");
	}
	
	@Test(priority=3)
	public void logout()
	{
		System.out.println("This is logout...");
	}
	
	
}
