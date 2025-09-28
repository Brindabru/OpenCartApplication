package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

	@Test (groups={"Sanity","Master"})
	public void verify_account_resiter() throws InterruptedException {
		
		try {
		logger.info("----Starting the test Execution---------------");
		
		HomePage hp= new HomePage(driver);
		logger.info("----Clicking My account---------------");
		hp.clickmyAccount();
		hp.clickregister();
		
		logger.info("----Clicking My Register accout---------------");
		
		AccountRegistrationPage register= new AccountRegistrationPage(driver);
		
		logger.info("----Providing customer details---------------");
		register.firstName(randomString().toUpperCase());
		register.lastName(randomString().toUpperCase());
		register.email(randomString() + "@gmail.com");
		register.telephone(randomnumber());
		
		String pswd= randomAlphanumeric();
		register.password(pswd);
		register.confpassword(pswd);
		register.policyCheckbx();
		register.btn_continue();
		
		logger.info("----validation---------------");
		
		String confirmation=register.confirmmsg();
		if (confirmation.equals("Your Account Has Been Created!"))
		{
		     Assert.assertTrue(true);
		}
		else
		{
			
			logger.error("Test failed");
			logger.debug("Debug logs");
			Assert.assertTrue(false);
		}
	
		}
		
		catch(Exception e) {
				
			Assert.fail();
		}
		
	}
	
}
