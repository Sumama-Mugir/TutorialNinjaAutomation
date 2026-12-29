package com.company.testcases;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.company.base.BaseTest;
import com.company.pages.AccountPage;
import com.company.pages.AccountSuccessPage;
import com.company.pages.HomePage;
import com.company.pages.RegisterPage;
import com.company.retry.RetryAnalyzer;
import com.company.utilities.ExcelUtils;
import com.company.utilities.Log;
import com.company.utilities.TestData;

public class RegisterTest extends BaseTest {

    private static final Logger logger = Log.getLogger();

    // Data Provider
    @DataProvider(name = "registrationData")
    public Object[][] registrationData() {

        return ExcelUtils.getSheetData("Register");

    }

    @Test(
        dataProvider = "registrationData",
        description = "Verify user registration functionality using Excel test data",
        retryAnalyzer = RetryAnalyzer.class
    )
    public void verifyingRegisterFunctionality(
            String firstName,
            String lastName,
            String email,
            String telephone,
            String password,
            String confirmPassword) {

        logger.info("========== Registration Test Started ==========");

        try {

            // Step 1: Navigate to Register Page
            logger.info("Step 1: Navigating to Registration Page");

            HomePage homePage = new HomePage(getDriver());

            homePage.clickMyAccount();
            homePage.clickRegister();

            logger.info("Registration page opened successfully");


            // Step 2: Enter Registration Details
            logger.info("Step 2: Entering Registration Details");

            RegisterPage registerPage = new RegisterPage(getDriver());

            registerPage.enterFirstName(firstName);
            registerPage.enterLastName(lastName);
            registerPage.enterEmail(TestData.makeUniqueEmail(email));
            registerPage.enterTelephone(telephone);
            registerPage.enterPassword(password);
            registerPage.enterConfirmPassword(confirmPassword);
            registerPage.acceptprivacyPolicy();
            registerPage.clickContinueBtn();

            logger.info("Registration form submitted successfully");


            // Step 3: Verify Account Success Page
            logger.info("Step 3: Verifying Account Success Page");

            AccountSuccessPage successPage = new AccountSuccessPage(getDriver());

            Assert.assertTrue(
                    successPage.isLogoutDisplayed(),
                    "Logout button is not displayed"
            );

            logger.info("Logout button verified successfully");


            // Temporary failure for screenshot testing
            // Remove this block after completing screenshot testing

            if (firstName.equalsIgnoreCase("John")) {

                logger.warn("Triggering temporary failure for screenshot testing");

                Assert.fail("Testing automatic screenshot capture");

            }


            String expectedHeading = "Your Account Has Been Created!";

            Assert.assertEquals(
                    successPage.getSuccessHeading(),
                    expectedHeading,
                    "Account success heading does not match"
            );

            logger.info("Account success heading verified successfully");


            // Step 4: Verify Success Page Details
            logger.info("Step 4: Verifying Success Page Details");

            String successContent = successPage.getSuccessContent();

            Assert.assertTrue(
                    successContent.contains(
                            "Congratulations! Your new account has been successfully created!"
                    ),
                    "Congratulations message is missing"
            );

            Assert.assertTrue(
                    successContent.contains(
                            "You can now take advantage of member privileges to enhance your online shopping experience with us."
                    ),
                    "Member privileges message is missing"
            );

            Assert.assertTrue(
                    successContent.contains(
                            "If you have ANY questions about the operation of this online shop, please e-mail the store owner."
                    ),
                    "Store owner contact message is missing"
            );

            Assert.assertTrue(
                    successContent.contains("contact us"),
                    "Contact us message is missing"
            );

            logger.info("All success page content verified successfully");


            // Step 5: Navigate to Account Page
            logger.info("Step 5: Navigating to Account Page");

            successPage.clickContinue();

            AccountPage accountPage = new AccountPage(getDriver());

            Assert.assertTrue(
                    accountPage.isAccountPageDisplayed(),
                    "Account page is not displayed"
            );

            logger.info("Account page verified successfully");

            logger.info("========== Registration Test Passed ==========");

        }
        catch (Exception | AssertionError e) {

            logger.error("Registration test execution failed", e);

            throw e;

        }

    }

}