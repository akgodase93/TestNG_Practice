package parallel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTestExecution 
{
	WebDriver driver;
	//String url1="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	@BeforeClass
	@Parameters({"browser","url"})
	public void setup(String browserName, String url)
	{
		browserName=browserName.toLowerCase();
		switch(browserName)
		{
			case "chrome":
				System.out.println("Launching chrome browser");
				driver=new ChromeDriver(); break;
				
			case "edge" :
				System.out.println("Launching edge browser");
				driver=new EdgeDriver(); break;
			
			case "firefox": 
				System.out.println("Launching firefox browser");
				driver=new FirefoxDriver();break;
			
			case "safari":
				System.out.println("Launching safari browser");
				driver=new SafariDriver(); break;
			
			default:
				System.out.println("Invalid browser name"); return;
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		
	}
	
	@Test
	public void testTitle()
	{
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	}
	
	@Test
	public void testURL()
	{
		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test
	public void  testLogo()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[contains(@src,'branding')]")));
		Assert.assertTrue(driver.findElement(By.xpath("//img[contains(@src,'branding')]")).isDisplayed());
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.close();
	}
	
	
}
