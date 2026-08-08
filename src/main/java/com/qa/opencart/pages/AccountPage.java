package com.qa.opencart.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountPage {
	
	private WebDriver driver;
	
	public AccountPage(WebDriver driver) {
		this.driver=driver;
		
	}

	private final By Header = By.xpath("//div[@id =\"content\"]");
	private final By logoutlink = By.linkText("Logout");
	private final By search = By.name("search");
	private final By searchIcon =  By.xpath("//input[@name =\"search\"]");
	
	public List<String> getAccPageHeader() {
		List<WebElement> headerslist= driver.findElements(Header);
		System.out.println("The total hearders are : " + headerslist.size());
		
		List<String> headerListValue = new ArrayList();
		
		for (WebElement e : headerslist) {
			String text = e.getText();
			headerListValue.add(text);
			}
		
		return headerListValue;
	}
	
	public boolean islogoutLinkExsists() {
		return driver.findElement(logoutlink).isDisplayed();
	}
	
	public void dosearch(String searchkey) {
		driver.findElement(search).sendKeys(searchkey);
		driver.findElement(searchIcon).click();
	}
}
