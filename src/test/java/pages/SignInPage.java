package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPage extends BasePage {

    public SignInPage(WebDriver driver) {
        super(driver);
    }

    private By email = By.cssSelector("input[data-qa=login-email]");
    private By password = By.cssSelector("input[data-qa=login-password]");
    private By dangNhap = By.cssSelector("button[data-qa=login-button]");
    private By loginFailedMessage = By.cssSelector("form[action='/login'] p");


    public void setEmail(String emailLogin)
    {
        waitForVisible(email);
        type(email,emailLogin);
    }public void setPassword(String passwordLogin)
    {
        waitForVisible(password);
        type(password,passwordLogin);
    }
    public void clickDn()
    {
        waitForVisible(dangNhap);
        click(dangNhap);
    }
    public String getLoginFailedMessage()
    {
        return getText(loginFailedMessage);
    }

}
