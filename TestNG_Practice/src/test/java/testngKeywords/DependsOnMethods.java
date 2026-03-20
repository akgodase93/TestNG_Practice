package testngKeywords;

import org.testng.Assert;
import org.testng.annotations.Test;

/*
 * 
1.openapp
2.login
3.search
4.advsearch
5.logout

 */
public class DependsOnMethods
{
	@Test
	public void openapp()
	{
		System.out.println("Open aplication");
	}
	
	@Test(dependsOnMethods= {"openapp"})
	public void login()
	{
		System.out.println("Login to the application");
		Assert.assertTrue(false);
	}
	
	@Test(dependsOnMethods= {"login"})
	public void search()
	{
		System.out.println("Search the item");
	}
	
	@Test(dependsOnMethods= {"login"})
	public void advancedSearch()
	{
		System.out.println("advanced search");
	}
	
	@Test(dependsOnMethods= {"login"})
	public void logout()
	{
		System.out.println("logout");
	}
	
	
	
		
}
