package com.company.pages;

import org.apache.logging.log4j.Logger;
import com.company.utilities.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.company.base.BasePage;

public class RegisterPage extends BasePage
{

	private static final Logger logger = Log.getLogger();
	
	public RegisterPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	private By firstName = By.id("input-firstname");
	private By lastName = By.id("input-lastname");
	private By email = By.id("input-email");
	private By telephone = By.id("input-telephone");
	private By password = By.id("input-password");
	private By confirmPassword = By.id("input-confirm");
	private By privacyPolicy = By.name("agree");
	private By continueBtn = By.xpath("//input[@type='submit']");
	
	public void enterFirstName(String fName)
	{
		logger.info("Entering first name");
		enterText(firstName,fName);
	}
	
	public void enterLastName(String lName)
	{
		logger.info("Entering last name");
		enterText(lastName, lName);
	}
	
	public void enterEmail(String emailAddress)
	{
		logger.info("Entering email address");
		enterText(email,emailAddress);
	}
	
	public void enterTelephone(String phone)
	{
		logger.info("Entering telephone number");
		enterText(telephone, phone);
	}
	
	public void enterPassword(String pass)
	{
		logger.info("Entering password");
		enterText(password, pass);
	}
	
	public void enterConfirmPassword(String passConfirm)
	{
		logger.info("Entering confirm password");
		enterText(confirmPassword, passConfirm);
	}
	
	public void acceptprivacyPolicy()
	{
		logger.info("Accepting privacy policy");
		click(privacyPolicy);
	}
	
	public void clickContinueBtn()
	{
		logger.info("Clicking Continue button");
		click(continueBtn);
	}
}
