package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;



//validation
/*Data is valid  - login success - test pass  - logout
Data is valid -- login failed - test fail

Data is invalid - login success - test fail  - logout
Data is invalid -- login failed - test pass
*/


public class TC003_LoginDDT extends BaseClass {
	
	@Test (dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="DataDriven")
	public void verify_loginDDT(String email, String password, String exp) throws InterruptedException {
		
		logger.info("------Started TC003_LoginDDT test case execution----------------- ");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickmyAccount();
		hp.clickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.username(email);
		lp.password(password);
		lp.clickLogin();
		
		MyAccountPage myacc= new MyAccountPage(driver);
		boolean confirmationmsg=myacc.isconfirmationmsgexist();
		 
		if(exp.equalsIgnoreCase("valid"))
		{
			if(confirmationmsg==true)
			{
				Thread.sleep(3000);
				myacc.logout();
				Assert.assertTrue(true);
			}	
			else
			{
				
				Assert.assertTrue(false);
			}
		}
		
         if(exp.equalsIgnoreCase("invalid"))
         {
        	        if(confirmationmsg==true)
        	        {
					myacc.logout();
					Assert.assertTrue(false);
				}
				else
				{
					Assert.assertTrue(true);
				}
			
			}
         }
		catch (Exception e) {
		   
		   Assert.fail("An exception occured" + e.getMessage());
		}
	
		logger.info("------Started TC003_LoginDDT test case execution----------------- ");
  }
}
