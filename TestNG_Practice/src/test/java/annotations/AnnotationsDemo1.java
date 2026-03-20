package annotations;

import org.testng.annotations.AfterMethod;
/*
 * 
 1. login
 2. Search
 3. logout
 4. login
 5. advanced search
 6. logout
 *
 */
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class AnnotationsDemo1 
{
	@BeforeMethod
	public void login()
	{
		System.out.println("System logged in successfully...");
	}
	
	@Test
	public void search()
	{
		System.out.println("Searched items successfully...");
	}
	
	@AfterMethod
	public void logout()
	{
		System.out.println("System logged out successfully...");
	}
	
	@Test(priority=2)
	public void advancedSearch()
	{
		System.out.println("Advanced Search items successfully...");
	}
	
}
