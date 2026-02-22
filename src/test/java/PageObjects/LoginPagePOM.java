package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePOM {

	public WebDriver driver;
	public LoginPagePOM(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement Login;
	
	@FindBy(xpath="//button[text()=' Sign Out ']")
	WebElement SignOut;
	
	
	public void setEmail(String email)
	{
		this.email.clear();
		this.email.sendKeys(email);
	}
	
	public void setPassword(String password)
	{
		this.password.clear();
		this.password.sendKeys(password);
	}
	
	public void login()
	{
		Login.click();
	}
	
	public void SignOut()
	{
		SignOut.click();
	}
}
