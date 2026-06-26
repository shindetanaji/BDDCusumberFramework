package com.qc.bdd.steps;

import java.io.IOException;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qc.bdd.utils.TestUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {

	WebElement email, pass, signin, logout;
	private WebDriver driver = DriverManager.getDriver();
	 
	@Given("To locate on email text-box & enter email {string}")
	public void to_locate_on_email_text_box_enter_email(String uName) throws IOException {
		email = driver.findElement(By.id("email"));
		email.clear();
		email.sendKeys(uName);
	}

	@Given("To locate on password text-box & enter password {string}")
	public void to_locate_on_password_text_box_enter_password(String uPass) throws IOException {
		pass = driver.findElement(By.id("password"));
		pass.clear();
		pass.sendKeys(uPass);
	}

	@When("To locate on submit button & click on it")
	public void to_locate_on_submit_button_click_on_it() throws IOException {
		signin = driver.findElement(By.xpath("//*[@type='submit']"));
		signin.click();
	}

	@Then("To verify user should be on {string}")
	public void to_verify_user_should_be_on(String expResult) throws IOException {
		String actResult =driver.getTitle();
		Assert.assertEquals(actResult, expResult);
	}

	@Then("To locate on logout button & click on it")
	public void to_locate_on_logout_button_click_on_it() throws IOException {
		logout = driver.findElement(By.id("hlogout"));
		logout.click();
	}
	
}
