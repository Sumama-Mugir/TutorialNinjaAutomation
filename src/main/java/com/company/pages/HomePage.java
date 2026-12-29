package com.company.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import com.company.base.BasePage;
import org.apache.logging.log4j.Logger;
import com.company.utilities.Log;

public class HomePage extends BasePage 
{
	private static final Logger logger = Log.getLogger();
	
	public HomePage(WebDriver driver) 
	{
		super(driver);
	}
	
	//Locators
	private By myAccount = By.xpath("//span[text()='My Account']");
	private By registerOption = By.xpath("//a[text()='Register']");
	
	//Actions
	
	public void clickMyAccount()
	{
		logger.info("Clicking My Account menu");

	    click(myAccount);

	    logger.info("My Account menu clicked successfully");
	}
	
	public void clickRegister()
	{
		logger.info("Clicking Register option");

	    click(registerOption);

	    logger.info("Register option clicked successfully");
	}
	

}
