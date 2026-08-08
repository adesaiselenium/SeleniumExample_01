package com.qa.opencart.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

import junit.framework.Assert;

public class LoginPageTest extends BaseTest{
	
	
	@Test
	public void LoginPageTitleTest() {
		String actualtitle=loginpage.getLoginPageTitle();
		Assert.assertEquals(actualtitle, "Account Login");
	}
	
	@Test
	public void LoginPageURLTest() {
		String actualURL=loginpage.getLoginPageURL();
		Assert.assertTrue(actualURL.contains("route=account"));
	}
	
	@Test
	public void isForgotpwdLinkExsitTest() {
		Assert.assertTrue(loginpage.isForgotPwdLinkExists());
	}
	
	@Test
	public void isLoginPageHeaderExsitTest() {
		Assert.assertTrue(loginpage.isheaderExists());
	}
	
	@Test
	public void loginTest() {
		accpage = loginpage.dologin("ashwini.sinchana27@gmail.com", "ashu");
		//assert.assertTrue(accpage.islogoutLinkExsists());
	}
	
	
	
	
}
