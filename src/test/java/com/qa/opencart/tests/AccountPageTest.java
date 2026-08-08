package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.pages.AccountPage;

public class AccountPageTest extends BaseTest {
	
	@BeforeClass
	public void accPageSetup() {
		
		accpage = loginpage.dologin("ashwini.sinchana27@gmail.com", "ashu");
		
	}
	
	@Test
	public void islogoutLinkExsists() {
		Assert.assertTrue(accpage.islogoutLinkExsists());
		
	}
	

}
