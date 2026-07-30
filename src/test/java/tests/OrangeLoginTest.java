package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.OrangeHomePage;
import pages.OrangeLoginPage;
import data.OrangeLoginExcelDataProvider;

public class OrangeLoginTest extends BaseTest {
    private OrangeLoginPage orangeLoginPage;


    @Test(
            dataProvider = "loginData",
            dataProviderClass = OrangeLoginExcelDataProvider.class
    )
    public void loginTest(
            String scenario,
            String username,
            String password,
            String expected
    ) {

        OrangeHomePage homePage = new OrangeHomePage(driver);
        OrangeLoginPage loginPage = new OrangeLoginPage(driver);
        driver.get(
                ConfigReader.getBaseUrl()
        );


        loginPage.login(username, password);

        switch (expected) {

            case "SUCCESS":
                Assert.assertTrue(homePage.isDashboardDisplayed());
                break;

            case "INVALID_CREDENTIAL":
                Assert.assertEquals(
                        loginPage.getInvalidCredentialMessage(),
                        "Invalid credentials"
                );
                break;

            case "USERNAME_REQUIRED":
                Assert.assertEquals(
                        loginPage.getUsernameRequiredMessage(),
                        "Required"
                );
                break;

            case "PASSWORD_REQUIRED":
                Assert.assertEquals(
                        loginPage.getPasswordRequiredMessage(),
                        "Required"
                );
                break;

            case "BOTH_REQUIRED":
                Assert.assertEquals(
                        loginPage.getUsernameRequiredMessage(),
                        "Required"
                );
                Assert.assertEquals(
                        loginPage.getPasswordRequiredMessage(),
                        "Required"
                );
                break;

            default:
                Assert.fail("Unexpected expected value: " + expected);
        }
    }
}
