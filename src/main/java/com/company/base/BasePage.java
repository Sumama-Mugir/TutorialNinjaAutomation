package com.company.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	protected WebDriver driver;
	protected WebDriverWait wait;

	// Constructor
	public BasePage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	}

	// 1. Click Element
	public void click(By locator) {

		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();

	}

	// 2. Enter Text
	public void enterText(By locator, String text) {

		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);

	}

	// 3. Get Text
	public String getText(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();

	}

	// 4. Clear Text
	public void clearText(By locator) {

		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).clear();

	}

	// 5. Check Element Displayed
	public boolean isElementDisplayed(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();

	}

	// 6. Check Element Enabled
	public boolean isElementEnabled(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isEnabled();

	}

	// 7. Check Element Selected
	public boolean isElementSelected(By locator) {

		return driver.findElement(locator).isSelected();

	}

	// 8. Wait Until Element Visible
	public WebElement waitForElementVisible(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}

	// 9. Wait Until Element Clickable
	public WebElement waitForElementClickable(By locator) {

		return wait.until(ExpectedConditions.elementToBeClickable(locator));

	}

	// 10. Select Dropdown By Visible Text
	public void selectDropdownByVisibleText(By locator, String text) {

		WebElement element = waitForElementVisible(locator);

		Select dropdown = new Select(element);

		dropdown.selectByVisibleText(text);

	}

	// 11. Get Attribute Value
	public String getAttribute(By locator, String attributeName) {

		return driver.findElement(locator).getAttribute(attributeName);

	}

	// 12. Get Page Title
	public String getPageTitle() {

		return driver.getTitle();

	}

	// 13. Get Current URL
	public String getCurrentURL() {

		return driver.getCurrentUrl();

	}

	// 14. Navigate Back
	public void navigateBack() {

		driver.navigate().back();

	}

	// 15. Refresh Page
	public void refreshPage() {

		driver.navigate().refresh();

	}

}
