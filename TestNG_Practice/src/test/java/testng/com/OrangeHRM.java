package testng.com;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHRM 
{
	WebDriver driver;
	@Test(priority=-1)
	public void openBrowser()
	{
		System.out.println("This is open browser...");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(priority=0)
	public void login()
	{
		System.out.println("This is login...");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		if(driver.findElement(By.xpath("//img[contains(@src,'logo')]")).isDisplayed())
		{
			System.out.println("Login successful..");
		}
	}
	
	@Test(priority=3)
	public void logout()
	{
		System.out.println("This is logout...");
		driver.findElement(By.xpath("//span/i")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		
	}
	
	@Test(priority=4)
	public void closeBrowser()
	{
		System.out.println("This is close browser...");
		driver.quit();
	}

}
