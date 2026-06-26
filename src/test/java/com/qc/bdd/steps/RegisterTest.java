package com.qc.bdd.steps;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterTest {

	WebElement regPageLink, rName, rMobile, rEmail, rPass, rSubmit;
	private WebDriver driver = DriverManager.getDriver();
	
	@Given("To click on register new membership link")
	public void to_click_on_register_new_membership_link() {
	    if(driver.getTitle().equals("Queue Codes | Log in")) {
	    	regPageLink = driver.findElement(By.linkText("Register a new membership"));
	    	regPageLink.click();
	    }
	}
	
	@Given("To locate name textbox & enter name {string}")
	public void to_locate_name_textbox_enter_name(String uName) {
	    rName = driver.findElement(By.id("name"));
	    rName.clear();
	    rName.sendKeys(uName);
	}
	
	@Given("To locate mobile textbox & enter mobile {string}")
	public void to_locate_mobile_textbox_enter_mobile(String uMobile) {
	    rMobile = driver.findElement(By.id("mobile"));
	    rMobile.clear();
	    rMobile.sendKeys(uMobile);
	}
	
	@Given("To locate email textbox & enter email {string}")
	public void to_locate_email_textbox_enter_email(String uEmail) {
	    rEmail = driver.findElement(By.id("email"));
	    rEmail.clear();
	    rEmail.sendKeys(uEmail);
	}
	@Given("To locate password textbox & enter password {string}")
	public void to_locate_password_textbox_enter_password(String uPass) {
	    rPass = driver.findElement(By.id("password"));
	    rPass.clear();
	    rPass.sendKeys(uPass);
	}
	
	@When("To locate submit button & click on it")
	public void to_locate_submit_button_click_on_it() {
	    rSubmit = driver.findElement(By.tagName("button"));
	    rSubmit.click();
	}
	
	@Then("To verify success message {string}")
	public void to_verify_success_message(String expResult) {
	    Alert alt = driver.switchTo().alert();
	    String actResult = alt.getText();
	    alt.accept();
	    Assert.assertEquals(actResult, expResult);
	}

	@Then("To verify register page title {string}")
	public void to_verify_register_page_title(String expResult) {
	    String actResult = driver.getTitle();
	    Assert.assertEquals(actResult, expResult);
	}



}
