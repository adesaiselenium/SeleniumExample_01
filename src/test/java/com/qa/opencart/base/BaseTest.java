package com.qa.opencart.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.AccountPage;
import com.qa.opencart.pages.LoginPage;

public class BaseTest {
	
	
	protected WebDriver driver;
	DriverFactory df;
	protected LoginPage loginpage;
	protected AccountPage accpage;
	
	@BeforeTest
	public void setup() {
		df = new DriverFactory();
		driver=df.initDriver("chrome");
		loginpage =  new LoginPage(driver);
		}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
