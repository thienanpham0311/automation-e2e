package flows;

import pages.AutoHomePage;
import pages.SignInPage;

public class LoginFlowAutomation
{
    private AutoHomePage autoHomePage;
    private SignInPage signInPage;


    public LoginFlowAutomation(
            AutoHomePage autoHomePage,
            SignInPage signInPage
    ){
        this.autoHomePage = autoHomePage;
        this.signInPage = signInPage;
    }

    public void login(
            String username,
            String password
    ) {

        autoHomePage.clickSignInSignUp();

        signInPage.setEmail(username);

        signInPage.setPassword(password);

        signInPage.clickDn();

    }
    public void loginUsingData(
            String username,
            String password
    ) {

        autoHomePage.clickSignInSignUp();

        signInPage.setEmail(username);

        signInPage.setPassword(password);

        signInPage.clickDn();
    }

}
