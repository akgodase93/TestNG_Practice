package testngKeywords;

import org.testng.annotations.Test;

public class TestPriorities
{
	@Test(priority=1)
	public void test1()
	{
		System.out.println("Postive integer priorty");
	}
	
	@Test(priority=-1)
	public void test2()
	{
		System.out.println("Negative integer priorty");
	}
	
	@Test(priority=0)
	public void test3()
	{
		System.out.println("Zero priorty");
	}
	
	@Test
	public void test4()
	{
		System.out.println("Default priorty(0)");
	}
	

	@Test(priority=0)
	public void test5()
	{
		System.out.println("Same priorty value &  alphabetical");
	}
}
