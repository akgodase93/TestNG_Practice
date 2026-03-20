package annotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BeforeAfterClassAnnotations {
	
	@BeforeClass
	public void login()
	{
		System.out.println("System logged in successfully...");
	}
	
	@Test
	public void search()
	{
		System.out.println("Searched items successfully...");
	}
	
	@AfterClass
	public void logout()
	{
		System.out.println("System logged out successfully...\n");
	}
	
	@Test(priority=2)
	public void advancedSearch()
	{
		System.out.println("Advanced Search items successfully...");
	}
	

}
