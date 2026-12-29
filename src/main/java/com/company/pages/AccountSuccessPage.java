package com.company.pages;

import org.apache.logging.log4j.Logger;
import com.company.utilities.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.company.base.BasePage;

public class AccountSuccessPage extends BasePage
{
	private static final Logger logger = Log.getLogger();
	
	public AccountSuccessPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	private By logoutLink = By.linkText("Logout");
	
	private By successHeading = By.xpath("//div[@id='content']//h1");
	
	private By successContent = By.id("content");
	
	private By continueButton = By.xpath("//a[text()='Continue']");
	
	//Actions
	public boolean isLogoutDisplayed()
	{
		logger.info("Checking Logout button visibility");
		return isElementDisplayed(logoutLink);
	}
	
	public String getSuccessHeading()
	{
		logger.info("Getting account success heading");
		return getText(successHeading);
	}
	
	public String getSuccessContent()
	{
		logger.info("Getting account success content");
		return getText(successContent);
	}
	
	public void clickContinue()
	{
		logger.info("Clicking Continue button on success page");
		click(continueButton);
	}
	
}
