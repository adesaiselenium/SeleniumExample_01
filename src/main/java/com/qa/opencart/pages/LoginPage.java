package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;

	private final By eMailID = By.id("input-email");
	private final By password = By.id("input-password");
	private final By loginbtn = By.xpath("//input[@value='Login']");
	private final By forgottenpwdlink = By.linkText("Forgotten Password");
	private final By header = By.tagName("h2");
	private final By shop = By.linkText("shop");
	
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;		
	}
	
	public String getLoginPageTitle() {
		String title = driver.getTitle();
		System.out.println("This page title is " + title);
		return title;
	}
	public String getLoginPageURL() {
		String url = driver.getCurrentUrl();
		System.out.println("This page URL is " + url);
		return url;
	}
	
	public boolean isForgotPwdLinkExists() {
		return driver.findElement(forgottenpwdlink).isDisplayed();
		
	}
	
	public boolean isheaderExists() {
		return driver.findElement(header).isDisplayed();
		
	}
	public AccountPage dologin(String username, String pwd) {
		System.out.println("Application Crednetails: " + username + " and " + password);
		driver.findElement(eMailID).sendKeys(username);
		driver.findElement(password).sendKeys(pwd);
		driver.findElement(loginbtn).click();
		return new AccountPage(driver);
	}
}
