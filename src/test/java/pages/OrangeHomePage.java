package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrangeHomePage extends BasePage {
    public OrangeHomePage(WebDriver driver) {
        super(driver);
    }
    private By dashboardHeader = By.cssSelector("span[class=oxd-topbar-header-breadcrumb]");

    public boolean isDashboardDisplayed()
    {
        waitForVisible(dashboardHeader);
        return isDisplayed(dashboardHeader);
    }

}
