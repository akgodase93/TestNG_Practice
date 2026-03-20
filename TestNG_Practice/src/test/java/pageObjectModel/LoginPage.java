package pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	//1.Constructor
	//2.Locators
	//3.Actions
	private WebDriver driver;
	
	//1. Constructor
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//2. Locators
	By txt_username_loc=By.xpath("//input[@name='username']");
	By text_password_loc=By.xpath("//input[@name='password']");
	By btn_login_loc=By.xpath("//button[@type='submit']");
	
	//3. Actions
	
	public void setUsername(String userName)
	{
		driver.findElement(txt_username_loc).sendKeys(userName);
	}
	
	public void setPassword(String password)
	{
		driver.findElement(text_password_loc).sendKeys(password);
	}
	
	public void clickLogin()
	{
		driver.findElement(btn_login_loc).click();
	}
}
