package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='user-name']") WebElement txt_username;
	@FindBy(xpath="//input[@id='password']") WebElement txt_pswd;
	@FindBy(xpath="//input[@id='login-button']") WebElement login_btn;
	
	public void username(String uname) {
		txt_username.sendKeys(uname);
	}
	
	public void password(String password) {
		txt_pswd.sendKeys(password);
	}
	
	public void login() {
		login_btn.click();
	}
}
