package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTestCase extends BaseClass {
	
	@Test (groups= {"Regression","Master"})
	public void loginDeatis() {
		logger.info("------Started TC_002_Login test case execution----------------- ");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickmyAccount();
		hp.clickLogin();
		Thread.sleep(5000);
		LoginPage lp = new LoginPage(driver);
		lp.username(p.getProperty("username"));
		lp.password(p.getProperty("password"));
		lp.clickLogin();
		
		MyAccountPage myacc= new MyAccountPage(driver);
		boolean confirmationpage=myacc.isconfirmationmsgexist();
		Thread.sleep(5000);
		Assert.assertEquals(confirmationpage, true);
		//Assert.assertEquals(confirmationpage, true, "Login failed");
		}
		
		catch(Exception e) {
			
			Assert.fail();
		}
		
		logger.info("------Finished TC_002_Login test case execution----------------- ");
	}
	
	

}
