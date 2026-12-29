package com.company.testcases;

import org.testng.annotations.Test;

import com.company.base.BaseTest;
import com.company.pages.HomePage;

public class HomePageTest extends BaseTest
{
	@Test
	public void verifyHomePageNevigation()
	{
		HomePage homePage = new HomePage(getDriver());
		
		homePage.clickMyAccount();
		homePage.clickRegister();
	}
}
