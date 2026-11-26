package tests;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("TheApp Mobile Application")
@Feature("Keyboard Interactions")
public class KeyboardTest extends BaseAndroidTest {

    private final By echoBoxLocator = By.xpath("//android.view.ViewGroup[@resource-id='Echo Box']");
    private final By messageInputLocator = By.xpath("//android.widget.EditText[@resource-id='messageInput']");
    private final By homeScreenLocator = By.xpath("//android.widget.TextView[@text=\"TheApp\"]");

    // Since we now use @BeforeClass in BaseAndroidTest, we must navigate back to the Home Screen before each test
    @BeforeMethod 
    public void returnToHomeScreen() {
        int maxAttempts = 5;
        int attempt = 0;
        while (driver.findElements(homeScreenLocator).isEmpty() && attempt < maxAttempts) {
            driver.navigate().back();
            attempt++;
        }
    }

    @Story("Hide Keyboard using built-in method")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that the keyboard can be successfully hidden via the hideKeyboard API")
    @Test(description = "Hide keyboard test")
    public void hideKeyboardTest() {
        openEchoBoxScreen();
        
        tapMessageInput();
        assertKeyboardState(true, "Keyboard should be visible after tapping input");
        
        collapseKeyboard();
        assertKeyboardState(false, "Keyboard should be hidden after calling hideKeyboard()");
    }

   @Story("Hide Keyboard using ENTER key")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Demonstrate FAILED status: Intentionally rigged assertion to show a Red Failure in Allure")
    @Test(description = "Press keyboard enter test (Intentional Failure Demo)")
    public void pressKeyboardEnterTest() {
        openEchoBoxScreen();
        
        tapMessageInput();
        assertKeyboardState(true, "Keyboard should be visible after tapping input");
        
        pressEnterKey();
        
        // REPLACED: Hardcode a forced assertion failure to guarantee a Red status
        Assert.fail("[INTENTIONAL FAIL DEMO] Forcing an assertion failure to generate a Red 'Failed' status for the exam.");
    }

    // --- Extracted @Step Methods for Allure ---

    @Step("Navigate to Echo Box screen")
    private void openEchoBoxScreen() {
        waitAndClick(echoBoxLocator);
        Assert.assertFalse(driver.findElements(messageInputLocator).isEmpty(), "'Echo Screen' isn't opened");
    }

    @Step("Tap on 'Say something new' input field")
    private void tapMessageInput() {
        driver.findElement(messageInputLocator).click();
    }

    @Step("Assert keyboard visibility is: {0}")
    private void assertKeyboardState(boolean expectedState, String errorMessage) {
        // driver.isKeyboardShown() is a built-in Appium method for AndroidDriver
        Assert.assertEquals(driver.isKeyboardShown(), expectedState, errorMessage);
    }

    @Step("Hide the keyboard using Appium driver")
    private void collapseKeyboard() {
        driver.hideKeyboard();
    }

    @Step("Press the ENTER key on the Android soft keyboard")
    private void pressEnterKey() {
        // Sends the native Android hardware Enter key event
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
    }
}