package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
	
	
	public AccountRegistrationPage(WebDriver driver) {
		
		super(driver);
	}
	
	
	//Registration Page locators
	
	@FindBy(xpath="//input[@id='input-firstname']") WebElement txt_firstname;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement txt_lastname;
	@FindBy(xpath="//input[@id='input-email']") WebElement txt_email;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement txt_telephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement txt_password;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement txt_confirmpassword;
	
	@FindBy(xpath="//input[@name='agree']") WebElement chk_policy;
	@FindBy(xpath="//input[@value='Continue']") WebElement btn_continue;
	@FindBy(xpath ="//h1[normalize-space()='Your Account Has Been Created!']") WebElement confmsg;
	
	
	
	//Action Methods
	
	public void firstName(String firstname) {
		
		txt_firstname.sendKeys(firstname);
	}
	
    public void lastName(String lastname) {
		
    	     txt_lastname.sendKeys(lastname);
	}
    
    public void email(String email) {
		
      	txt_email.sendKeys(email);
     }
    
    public void telephone(String telephone) {
		
    	    txt_telephone.sendKeys(telephone);
    }
    
    public void password(String password) {
		
    	   txt_password.sendKeys(password);
     }
    
    public void confpassword(String conpswd) {
		
    	txt_confirmpassword.sendKeys(conpswd);
  }
    
    public void policyCheckbx() {
		
      	chk_policy.click();
    }
    
   public void btn_continue() {
		
	   btn_continue.click();
    }
   
   public String confirmmsg() {
	   
	   String conirm_msg=confmsg.getText(); 
	   return conirm_msg;
   }

}
