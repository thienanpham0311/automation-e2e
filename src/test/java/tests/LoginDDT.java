package tests;

import base.BaseTest;
import config.ConfigReader;
import data.LoginExcelDataProvider;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import data.LoginDataProvider;
import flows.LoginFlowAutomation;
import pages.AutoHomePage;
import pages.AccountHomePage;
import pages.SignInPage;
import retry.Retry;



import static org.testng.Assert.assertEquals;

public class LoginDDT extends BaseTest {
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
    }
    @Test(
            dataProvider = "loginData",
            dataProviderClass = LoginDataProvider.class
    )
    public void loginTest(
            String username,
            String password, boolean expectedSuccess
    ) {

        loginFlowAutomation.loginUsingData(
                username,
                password
        );
        if (expectedSuccess) {

            assertEquals(
                    accountHomePage.getLoggedInUsername(),
                    "an pham"
            );

        } else {

            //assertEquals(signInPage.getLoginFailedMessage(),
              //      "Your email or password is incorrect!");

        }
    }
    @Test(
            dataProvider = "loginExcelData",
            dataProviderClass = LoginExcelDataProvider.class,
            retryAnalyzer = Retry.class
    )
    public void testReadLoginExcel(
            String username,
            String password,
            boolean expected) {

        /*System.out.println(
                email + " | " +
                        password + " | " +
                        expected
        );*/
        {

            loginFlowAutomation.loginUsingData(
                    username,
                    password
            );
            if (expected) {

                assertEquals(
                        accountHomePage.getLoggedInUsername(),
                        "an pham"
                );

            } else {

                //assertEquals(signInPage.getLoginFailedMessage(),
                //      "Your email or password is incorrect!");

            }
        }
    }
}
