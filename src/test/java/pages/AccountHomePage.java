package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;


public class AccountHomePage extends BasePage {
    public AccountHomePage(WebDriver driver) {
        super(driver);
    }
    private By username = By.cssSelector("li a b");

    public String getLoggedInUsername() {
        return getText(username);
    }

}
