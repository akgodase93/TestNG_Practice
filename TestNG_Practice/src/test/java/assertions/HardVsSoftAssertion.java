package assertions;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertion 
{
	@Test
	public void hardAssertion()
	{
		System.out.println("Hard Assertion started");
		Assert.assertTrue(true);
		
		System.out.println("Hard Assertion is completed"); //this statement will not be executed
	}
	
	
	@Test
	public void SoftAssertion()
	{
		System.out.println("Soft Assertion started");
		SoftAssert sa=new SoftAssert();
		sa.assertTrue(false);
		System.out.println("Soft Assertion is completed"); //this statement will  be executed
		sa.assertAll(); //this statement is mandatory for the assertions at the end of test method
	}
}
