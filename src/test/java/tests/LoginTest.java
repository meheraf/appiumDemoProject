package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// @Epic and @Feature organize this class under the "Behaviors" tab in the Allure Report
@Epic("TheApp Mobile Application")
@Feature("Authentication Module")
public class LoginTest extends BaseAndroidTest {

    private static final String USERNAME = "alice";
    private static final String PASSWORD = "mypassword";

    private final By loginScreenLocator = By.xpath("//android.view.ViewGroup[@resource-id='Login Screen']");
    private final By usernameLocator = By.xpath("//android.widget.EditText[@resource-id='username']");
    private final By passwordLocator = By.xpath("//android.widget.EditText[@resource-id='password']");
    private final By loginBtnLocator = By.xpath("//android.widget.Button[@resource-id='loginBtn']");
    private final By logoutBtnLocator = By.xpath("//android.widget.Button[@content-desc='Logout']");
    private final By loginAsTxtLocator = By.xpath("//android.widget.TextView[contains(@text, 'You are logged in as')]");
    private final By backButtonLocator = By.xpath("//android.widget.ImageButton[@content-desc='Navigate Up']");
    private final By homeScreenLocator = By.xpath("//android.widget.TextView[@text=\"TheApp\"]");

    @BeforeMethod 
    public void setUp() {
        int maxAttempts = 5;
        int attempt = 0;
        while (driver.findElements(homeScreenLocator).isEmpty() && attempt < maxAttempts) {
            driver.navigate().back();
            attempt++;
        }
    }

    // @Story, @Severity, and @Description enrich the Test Case details in the report
    @Story("Valid User Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that a user can log in with valid credentials and view the welcome message")
    @Test(description = "Successful login test")
    public void loginTest() {
        // Calling the @Step annotated methods below
        openLoginScreen();
        enterCredentials(USERNAME, PASSWORD);
        tapLoginButton();
        verifyLoggedInStatus(USERNAME);
    }

    // --- Extracted @Step Methods for Allure Reporting ---

    @Step("Open the Login Screen")
    private void openLoginScreen() {
        waitAndClick(loginScreenLocator);
        Assert.assertFalse(driver.findElements(loginBtnLocator).isEmpty(), "'Login' screen isn't opened");
    }

    // {0} and {1} automatically pull the passed parameters into the Allure step title
    @Step("Enter username '{0}' and password '{1}'")
    private void enterCredentials(String user, String pass) {
        //TODO: input username and password
        driver.findElement(usernameLocator).sendKeys(user);
        driver.findElement(passwordLocator).sendKeys(pass);
    }

    @Step("Tap the login button")
    private void tapLoginButton() {
        //TODO: tap login button
        driver.findElement(loginBtnLocator).click();
    }

    @Step("Verify that the welcome text displays the username '{0}'")
    private void verifyLoggedInStatus(String expectedUser) {
        //TODO: get full text from the label that contains 'You are logged in as'
        String loginAsText = driver.findElement(loginAsTxtLocator).getText();
        //TODO: assert that the full text contains the username
        Assert.assertTrue(loginAsText.contains(expectedUser), "'You are logged in as " + expectedUser + "' isn't displayed");
    }

    // Adding @Step here records the teardown process nicely in the report
    @Step("Logout and navigate back to Home Screen")
    @AfterMethod
    public void logout() {
        int maxAttempts = 5;
        int attempt = 0;
        driver.findElement(logoutBtnLocator).click();
        while (driver.findElements(homeScreenLocator).isEmpty() && attempt < maxAttempts) {
            driver.navigate().back();
            attempt++;
        }
    }
}