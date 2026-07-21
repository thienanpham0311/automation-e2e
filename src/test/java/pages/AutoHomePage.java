package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutoHomePage extends BasePage
{

    public AutoHomePage(WebDriver driver) {
        super(driver);
    }
    //locator
    private By signInBtn = By.cssSelector("a[href='/login']");

    public void clickSignInSignUp()
    {
        waitForClickable(signInBtn);
        click(signInBtn);
    }
}
