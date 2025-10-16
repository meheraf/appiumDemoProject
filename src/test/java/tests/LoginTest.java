package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseAndroidTest {

    private static final String USERNAME = "alice";
    private static final String PASSWORD = "mypassword";

    private final By loginScreenLocator = By.xpath("//android.view.ViewGroup[@resource-id='Login Screen']");
    private final By usernameLocator = By.xpath("//android.widget.EditText[@resource-id='username']");
    private final By passwordLocator = By.xpath("//android.widget.EditText[@resource-id='password']");
    private final By loginBtnLocator = By.xpath("//android.widget.Button[@resource-id='loginBtn']");
    private final By logoutBtnLocator = By.xpath("//android.widget.Button[@content-desc='Logout']");
    private final By loginAsTxtLocator = By.xpath("//android.widget.TextView[contains(@text, 'You are logged in as')]");

    @Test
    public void loginTest() {
        waitAndClick(loginScreenLocator);
        Assert.assertFalse(driver.findElements(loginBtnLocator).isEmpty(), "'Login' screen isn't opened");

        //TODO: input username and password
        //TODO: tap login button
        //TODO: get full text from the label that contains 'You are logged in as'
        //TODO: assert that the full text contains the username
    }

    @AfterMethod
    public void logout() {
        //TODO: add the logic for logout postcondition
    }
}
