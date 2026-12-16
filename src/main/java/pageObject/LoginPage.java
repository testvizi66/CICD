package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponent.AbstractComponent;

public class LoginPage extends AbstractComponent{
	
	WebDriver driver;
	public LoginPage(WebDriver driver){
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy (id="userEmail")
	WebElement email_textbox;
	
	@FindBy (id="userPassword")
	WebElement password_textbox;
	
	@FindBy (id="login")
	WebElement login_button;
	
	@FindBy (xpath = "//i[@class='fa fa-home']/parent::button")
	WebElement home_icon;
	
	@FindBy (xpath="//i[@class='fa fa-sign-out']/parent::button")
	WebElement sign_out_potion;
	
	@FindBy(css="div[class*='flyInOut ']")
    WebElement errormsg;
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	
	public void login(String email,String password) {
		email_textbox.sendKeys(email);
		password_textbox.sendKeys(password);
		login_button.click();
	}
	
	public boolean verify_Login_success() {
		boolean booleanValueforHome_icon=home_icon.isDisplayed();
		return booleanValueforHome_icon;
	}
	
	
	
	public void signOut_user() {
		sign_out_potion.click();
	}
	
	public String errorMessage() {
		waitForWebElementToAppear(errormsg);
		return errormsg.getText();
	}
	
	
	

}
