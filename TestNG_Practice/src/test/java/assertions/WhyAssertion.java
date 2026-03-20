package assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class WhyAssertion
{
	@Test
	public void test1()
	{
		String actual="Akshay";
		String expected="Aksha";
				
				if(actual.equals(expected))
				{
					System.out.println("Test passed");
				}
		
				else
				{
					System.out.println("Test failed");
				}
				
				//test will be always passed in testng only console message will be different 
				
				
	}
	
	@Test
	public void test2()
	{
		String actual="Akshay";
		String expected="Aksha";
				
				if(actual.equals(expected))
				{
					System.out.println("Test passed");
					Assert.assertTrue(true);
				}
		
				else
				{
					System.out.println("Test failed");
					Assert.fail();
				}
				
	}
	
	

}
