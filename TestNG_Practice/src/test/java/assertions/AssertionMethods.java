package assertions;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AssertionMethods 
{
	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
	}
	
	// 1. assertEquals
	@Test
	public void assertEqual()
	{
		
			String actualTitle=driver.getTitle();
			String expectedTitle="Google";
			
			Assert.assertEquals(actualTitle, expectedTitle,"Title not matched");
			//Assert.assertEquals(123,123); //passed
			//Assert.assertEquals("123",123); //failed
			
			
	}
	
	//2.assertNotEqual()
	@Test
	public void assertNotEqual()
	{
		
			String actualTitle=driver.getTitle();
			String expectedTitle="Gogle";
			
			Assert.assertNotEquals(actualTitle, expectedTitle,"title should not be matched");
			//Assert.assertNotEquals(123,123); //failed
			//Assert.assertEquals(123,"123"); //passed
			//Assert.assertEquals(123,"abc"); //passed
	}
	
	// 3. assertTrue
	@Test
	public void asserttrue()
	{
		
			String actualTitle=driver.getTitle();
			String expectedTitle="Google";
			
			Assert.assertTrue(actualTitle.equals(expectedTitle),"Title should be matched");
			//Assert.assertTrue(1==1) //passed
			//Assert.assertTrue(1==2) //failed
			//Assert.assertTrue(true) //passed
			//Assert.assertTrue(false) //failed
	}
	
	// 4. assertFalse
		@Test
		public void assertfalse()
		{
			
				String actualTitle=driver.getTitle();
				String expectedTitle="Gogle";
				
				Assert.assertFalse(actualTitle.equals(expectedTitle),"title should not be matched");
				//Assert.assertFalse(1==1) //failed
				//Assert.assertFalse(1==2) //passed
				//Assert.assertFalse(true) //failed
				//Assert.assertFalse(false) //passed
		}
	
	// 5. assertNull
				@Test
				public void assertNulll()
				{
					
						String actualTitle=driver.getTitle();
						
						Assert.assertNull(actualTitle.isBlank(),"title should not be matched");
						
				}
				
	// 6. assertNotNull
				@Test
				public void assertNotNulll()
				{
					
						String actualTitle=driver.getTitle();
						
						Assert.assertNotNull(actualTitle.isBlank(),"title should not be matched");
						
				}		
				
	//7. fail
		
				@Test
				public void Fail()
				{
					Assert.fail("Intentionaly made it to fail");
				}
		
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
}
