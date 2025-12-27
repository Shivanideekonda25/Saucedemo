package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddToCartPage extends BasePage{
	
	public AddToCartPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']") WebElement product1;
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-fleece-jacket']") WebElement product2;
	
	@FindBy(xpath="//a[@class='shopping_cart_link']") WebElement cartIcon;
	@FindBy(xpath="//button[@id='checkout']") WebElement checkout;
	@FindBy(xpath="//input[@id='first-name']") WebElement txt_firstName;
	@FindBy(xpath="//input[@id='last-name']") WebElement txt_lastName;
	@FindBy(xpath="//input[@id='postal-code']") WebElement txt_postalcode;
	@FindBy(xpath="//input[@id='continue']") WebElement continuebtn;
	@FindBy(xpath="//div[@class='summary_total_label']") WebElement total_txt;
	@FindBy(xpath="//button[@id='finish']") WebElement finish;
	@FindBy(xpath="//h2[normalize-space()='Thank you for your order!']") WebElement final_txt;
	
	public void btn_product1() {
		product1.click();
	}
	
	public void btn_product2() {
		product2.click();
	}
	
	public void btn_cart() {
		cartIcon.click();
	}
	
	public void btn_checkout() {
		checkout.click();
	}
	
	public void firstName(String fName) {
		txt_firstName.sendKeys(fName);
	}
	
	public void lastName(String lName) {
		txt_lastName.sendKeys(lName);
	}
	
	public void postalCode(String pcode) {
		txt_postalcode.sendKeys(pcode);
	}
	
	public void continuebutton() {
		continuebtn.click();
	}
	
	public String totalvalidation() {
		return total_txt.getText();
	}
	
	public void btn_finish() {
		finish.click();
	}
	
	public String finaltxtvalidation() {
		String validationtxt= final_txt.getText();
		return validationtxt;
	}

}
