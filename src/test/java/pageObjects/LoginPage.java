package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtlogin;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpsw;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement lnkLogin;
	
	public void setEmail(String email)
	{
		txtlogin.sendKeys(email);
	}
	
	public void setPassword(String password)
	{
		txtpsw.sendKeys(password);
	}
	
	public void clickLogin()
	{
		lnkLogin.click();
	}
}
