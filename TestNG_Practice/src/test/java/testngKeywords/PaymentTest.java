package testngKeywords;

import org.testng.annotations.Test;

public class PaymentTest {
	
	@Test(priority=1,groups= {"sanity","regression","functional"})
	public void PaymentInRs()
	{
		System.out.println("This is payment in Rupees");
	}
	
	@Test(priority=1,groups= {"sanity","regression","functional"})
	public void PaymentInDollers()
	{
		System.out.println("This is payment in Rupees");
	}



}
