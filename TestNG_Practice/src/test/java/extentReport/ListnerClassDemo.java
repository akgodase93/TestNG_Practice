package extentReport;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


//@Listeners(ExtentReportManager.class)
public class ListnerClassDemo 
{
	WebDriver driver;
	@BeforeClass
	@Parameters({"browser","url"})
	public void setup(String browser, String url)
	{
		browser=browser.toLowerCase();
		
		switch(browser)
		{
			case "chrome":
				System.out.println("Launching Chrome Browser...");
				driver=new ChromeDriver();break;
				
			case "edge":
				System.out.println("Launching Chrome Browser...");
				driver=new EdgeDriver();break;	
			default:
				System.out.println("Invalid browser name");
				return;
		}
		
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test
	public void testTitle()
	{
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	
	@Test
	public void testURL()
	{
		Assert.assertEquals(driver.getCurrentUrl(), "www.ornagehrm.com");
	}
	
	@Test(dependsOnMethods={"testURL"})
	public void testLogo()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[contains(@src,'branding')]")));
		Assert.assertTrue(driver.findElement(By.xpath("//img[contains(@src,'branding')]")).isDisplayed());
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
}
