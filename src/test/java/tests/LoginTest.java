package tests;

import base.BaseTest;
import config.ConfigReader;
import data.LoginDataProvider;
import data.TestDataReader;
import flows.LoginFlowAutomation;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AccountHomePage;
import pages.AutoHomePage;
import pages.SignInPage;
import static org.testng.Assert.assertEquals;
import data.LoginDataProvider;

public class LoginTest extends BaseTest {
    private AccountHomePage accountHomePage;
    private AutoHomePage autoHomePage;
    private SignInPage signInPage;
    private LoginFlowAutomation loginFlowAutomation;
    @BeforeMethod
    public void loginBeforeEachTest() {

        autoHomePage =
                new AutoHomePage(driver);
        signInPage = new SignInPage(driver);

        accountHomePage =
                new AccountHomePage(driver);

        loginFlowAutomation =
                new LoginFlowAutomation(
                        autoHomePage,
                        signInPage
                );

        driver.get(
                ConfigReader.getBaseUrl()
        );

        loginFlowAutomation.login(
                TestDataReader.readDefaultUsername("admin"),
                TestDataReader.readDefaultPassword("admin")
        );
    }
    @Test
    public void verifyLoggedInUser() {

        assertEquals(
                accountHomePage.getLoggedInUsername(),
                "an pham"
        );
    }


}
