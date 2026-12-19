package tests;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;

import TestComponents.BasetestPra;
import pageObject.LoginPage;

public class SubmitOrder extends BasetestPra {
    //submitOrder class page
	public LoginPage loginpage;
	
	@Test
	public void openApplication() throws IOException {
		loginpage=launchApplication();
	}
	
    @Test(priority=0,dependsOnMethods ="openApplication" )
    public void userLoginForvalid() throws IOException {
        loginpage.login("rameshtalekar15@gmail.com","Ramesh@15");
        boolean value=loginpage.verify_Login_success();
        Assert.assertTrue(value, "user not log in successfully");
    }
    
    @Test(priority=1)
    public void logout() {
    	loginpage.signOut_user();
    	refreshPage();
    }
    
    @Test(dependsOnMethods = "logout",priority = 2)
    public void loginForInvalid() {
    	loginpage.login("rameshtalekar15@gmail.com","Ramesh@");
    	System.out.println(loginpage.errorMessage());
    	Assert.assertEquals("Incorrect email orpassword.", loginpage.errorMessage());
    	
    }
    
    @Test(priority = 2)
    public void readDataFromJson() throws IOException {
    	JsonNode da=readdata();
    	System.out.println(da.get("email").asText());
    	System.out.println(da.get("password").asText());
    }
    
    @Test(priority=3 )
    public void userLogin() throws IOException {
        loginpage.login("rameshtalekar15@gmail.com","Ramesh@15");
        boolean value=loginpage.verify_Login_success();
        Assert.assertTrue(value, "user not log in successfully");
    }
}  