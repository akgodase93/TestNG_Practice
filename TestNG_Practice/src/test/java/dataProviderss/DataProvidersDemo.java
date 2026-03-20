package dataProviderss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvidersDemo {
	
	WebDriver driver;
	
	@BeforeClass
	public void setup() throws InterruptedException
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	}
	
	@Test(dataProvider="dp")
	public void test(String un, String pwd) throws InterruptedException
	{
	
		WebElement email=driver.findElement(By.id("input-email"));
					email.clear();
					email.sendKeys(un);
		WebElement password=driver.findElement(By.id("input-password"));
					password.clear();
					password.sendKeys(pwd);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(2000);
		Boolean myaccount=driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed();
		
		if(myaccount)
		{
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.xpath("//div[@id='top-links']/ul/li[2]/ul/li[5]")).click();
			//driver.findElement(By.xpath("//a[text()='Continue']")).click();
			driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
			Assert.assertTrue(true);
		}
		else
		{
			Assert.fail();
		}
	}
	
//	@DataProvider(name="dp")
//	public Object[][] loginData()
//	{
//		Object data [][] ={
//							{"akgodase@gmail","pass123"},
//							{"godase@gmail.com","pass123"},
//							{"ak@gmail.com","pass123"},
//							{"akgodase@gmail.com","Ak@1234"},
//							{"akgodase@gmail.com","Ak@1234"}
//						};
//		return data;
//		
//	}
	
	
	@DataProvider(name="dp",indices= {0,3,4})
	public Object[][] loginData()
	{
		Object data [][] ={
							{"akgodase@gmail","pass123"},
							{"godase@gmail.com","pass123"},
							{"ak@gmail.com","pass123"},
							{"akgodase@gmail.com","Ak@1234"},
							{"akgodase@gmail.com","Ak@1234"}
						};
		return data;
		
	}
	
	@AfterClass
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.close();
	}

}
