package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage {
	
	
	public HomePage(WebDriver driver){
		
		super(driver);
		
	}
	
	
	//Homepage Locators
	
	@FindBy(xpath="//span[normalize-space()='My Account']") WebElement link_MyAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']") WebElement link_Register;
	
	@FindBy(xpath="//a[normalize-space()='Login']") WebElement link_login;
	
	
	//Action Methods
	
	public void clickmyAccount() {
		
		link_MyAccount.click();
		
	}
	
    public void clickregister() {
		
    	    link_Register.click();
		
	}
    
    public void clickLogin()
    {
    	    link_login.click();
    }
}
