package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddToCartPage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC002_AddToCartPage extends BaseClass{

	@Test(priority=1, groups={"Regression","Master"})
	public void ShoppingApp_AddToCartPage() throws InterruptedException {
		try {
		logger.info("****Starting the TC002_AddToCartPage Execution****");
		LoginPage LP = new LoginPage(driver);
		LP.username("standard_user");
		LP.password("secret_sauce");
		LP.login();
		
		AddToCartPage AP=new AddToCartPage(driver);
		AP.btn_product1();
		AP.btn_product2();
		Thread.sleep(3000);
		
		AP.btn_cart();
		AP.btn_checkout();
		AP.firstName(RandomString().toUpperCase());
		AP.lastName(RandomString().toUpperCase());
		AP.postalCode(RandomNum());
		AP.continuebutton();
		String totalvalue=AP.totalvalidation();
		System.out.println(totalvalue);
		AP.btn_finish();
		System.out.println(AP.finaltxtvalidation());
		Assert.assertEquals(AP.finaltxtvalidation(), "Thank you for your order!");
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("****Completed the TC002_AddToCartPage Execution****");
	}
}
