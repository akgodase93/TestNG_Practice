package testngKeywords;

import org.testng.annotations.Test;

public class SignUpTest {
	
	@Test(priority=1,groups= {"regression"})
	public void signUpByFacebook()
	{
		System.out.println("This is signup by facebook");
	}
	
	@Test(priority=2,groups= {"regression"})
	public void signupByEmail()
	{
		System.out.println("This is signup by email");
	}
	
	@Test(priority=3,groups= {"regression"})
	public void signUpByTwitter()
	{
		System.out.println("This is signup by twitter");
	}



}
