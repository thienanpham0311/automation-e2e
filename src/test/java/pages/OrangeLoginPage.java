package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrangeLoginPage extends BasePage {
    public OrangeLoginPage(WebDriver driver) {
        super(driver);
    }

    private By usernameInput = By.cssSelector("input[name=username]");
    private By passwordInput = By.cssSelector("input[name=password]");
    private By loginButton = By.cssSelector("button[type=submit]");
    private final By usernameRequired =
            By.xpath("//input[@name='username']/ancestor::div[contains(@class,'oxd-input-group')]//span");

    private final By passwordRequired =
            By.xpath("//input[@name='password']/ancestor::div[contains(@class,'oxd-input-group')]//span");
    private By invalidCredentialMessage = By.cssSelector("p.oxd-alert-content-text");

    public void enterUsername(String username) {
        waitForVisible(usernameInput);
        type(usernameInput, username);
    }

    public void enterPassword(String password) {
        waitForVisible(passwordInput);
        type(passwordInput, password);
    }

    public void clickLoginButton() {
        waitForClickable(loginButton);
        click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public String getUsernameRequiredMessage() {
        return getText(usernameRequired);
    }

    public String getPasswordRequiredMessage() {
        return getText(passwordRequired);
    }
    public String getInvalidCredentialMessage()
    {
        waitForVisible(invalidCredentialMessage);
        return getText(invalidCredentialMessage);
    }


}
