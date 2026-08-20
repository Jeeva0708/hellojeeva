package com.stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.pages.LoginPage;

import baseclass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions extends BaseClass {

	LoginPage login = new LoginPage();

	@Given("User is on login page")
	public void user_is_on_login_page() {
		openBrowser();
	}

	@When("User enters valid username {string}")
	public void user_enters_valid_username(String username) {
		login.username(username);

	}

	@When("User enters valid password {string}")
	public void user_enters_valid_password(String Password) {
		login.password(Password);
	}

	@When("User clicks on the login button")
	public void user_clicks_on_the_login_button() {
		login.loginBtn();
	}

	@Then("User should be redirected to the homepage")
	public void user_should_be_redirected_to_the_homepage() {

	}

	@Then("User should see their profile name displayed")
	public void user_should_see_their_profile_name_displayed() {

	}

}
