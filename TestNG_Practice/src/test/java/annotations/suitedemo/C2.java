package annotations.suitedemo;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 {
	
	
	@AfterTest
	public void logout()
	{
		System.out.println("This is after test logout method from C2 class");
	}
	
	@Test
	public void advancedSearch()
	{
		System.out.println("This is Advanced search method from C2 class");
	}
	
	

}
