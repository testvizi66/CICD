package stepDefinitionFiles;

import java.io.IOException;

import org.testng.Assert;

import TestComponents.BasetestPra;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest extends BasetestPra {
	
	@Given("User should be on login page.")
	public void User_should_be_on_login_page() throws IOException {
		loginpage=launchApplication();	
	}
	
	@When("Enter valid username {string} and password {string}.")
	public void Enter_valid_username_And_Password(String username,String password) throws IOException {
		loginpage.login(username,password);
	}
	
	@Then("User should successfully login.")
	public void User_should_successfully_login() {
		boolean value=loginpage.verify_Login_success();
        Assert.assertTrue(value, "user not log in successfully");
	}

}
