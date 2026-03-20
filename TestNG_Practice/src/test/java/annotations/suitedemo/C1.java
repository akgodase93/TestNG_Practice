package annotations.suitedemo;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {

	@BeforeTest
	public void login()
	{
		System.out.println("This is Before test login method from C1 class");
	}
	
	
	@Test
	public void search()
	{
		System.out.println("This is search method from C1 class");
	}
	
	
	
	

}
