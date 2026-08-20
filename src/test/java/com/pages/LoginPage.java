package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseclass.BaseClass;

public class LoginPage extends BaseClass {

	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	private WebElement username;

	@FindBy(id = "password")
	private WebElement password;

	@FindBy(xpath = "//input[@id='login']")
	private WebElement LoginBtn;

	public WebElement getUserName() {
		return username;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLoginBtn() {
		return LoginBtn;
	}

	public void username(String username) {
//	WebElement e =	driver.findElement(By.id("username"));
//	e.sendKeys(username);
		getUserName().sendKeys(username);
	}
	public void password(String Password) {
		getPassword().sendKeys(Password);
	}
	public void loginBtn() {
		getLoginBtn().click();;
	}
}
