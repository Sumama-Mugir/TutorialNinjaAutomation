package com.company.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.company.base.BasePage;

public class AccountPage extends BasePage
{

	public AccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	private By editAccountInformation = By.xpath("//a[text()='Edit your account information']");
	
	//Actions
	public boolean isAccountPageDisplayed()
	{
		return isElementDisplayed(editAccountInformation);
	}
}
