package pageObjectModel;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory {
	
	//1. Constructor
	//2. Locators
	//3. Actions
	
	WebDriver driver;
	
	public LoginPageFactory(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//2.Locators
	@FindBy(xpath="//input[@name='username']") WebElement txt_username;
	
	//@FindBy(xpath="//input[@name='password']") WebElement txt_password;
	@FindBy(how=How.XPATH, using="//input[@name='password']") WebElement txt_password;
	
	@FindBy(xpath="//button[@type='submit']") WebElement btn_login;
	@FindBy(tagName="a") List<WebElement> allLinks;
	@FindBy(xpath="//span [@class='oxd-userdropdown-tab']/i") WebElement logoutLogo;
	@FindBy(xpath="//a[text()='Logout']") WebElement logoutLink	;
	
	
	//3.Actions
	public void setUsername(String userName)
	{
		txt_username.sendKeys(userName);
		
	}
	
	public void setPassword(String pass)
	{
		txt_password.sendKeys(pass);
	}
	
	public void clickLogin()
	{
		btn_login.click();
	}
	
	public void logout()
	{
		logoutLogo.click();
		logoutLink.click();
	}
}
