package testCases;

import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC001_LoginPage extends BaseClass {

	
	@Test(groups= {"Sanity","Master"})
	public void ShoppingApp_LoginPage() {
		logger.info("****Starting the TC001_LoginTest Execution****");
		LoginPage LP = new LoginPage(driver);
		
		LP.username("standard_user");
		LP.password("secret_sauce");
		LP.login();
		
		logger.info("****Finished the TC001_LoginTest Execution****");
		
	}
	
	
}
