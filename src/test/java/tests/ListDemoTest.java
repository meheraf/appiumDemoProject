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
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("TheApp Mobile Application")
@Feature("List Interactions")
public class ListDemoTest extends BaseAndroidTest {

    private final By listDemoLocator = By.xpath("//android.view.ViewGroup[@resource-id='List Demo']");
    private final By scrollViewLocator = By.className("android.widget.ScrollView");
    private final By scienceSoftLocator = By.xpath("//android.view.ViewGroup[@resource-id='ScienceSoft']");
    private final By homeScreenLocator = By.xpath("//android.widget.TextView[@text=\"TheApp\"]");

    // Ensures the app returns to the main menu before each test runs
    @BeforeMethod 
    public void returnToHomeScreen() {
        int maxAttempts = 5;
        int attempt = 0;
        while (driver.findElements(homeScreenLocator).isEmpty() && attempt < maxAttempts) {
            driver.navigate().back();
            attempt++;
        }
    }

    @Story("Scroll to specific list element")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that a user can scroll down the list until the ScienceSoft element becomes visible")
    @Test(description = "Valid scroll list test (Completed TODOs)")
    public void scrollListTest() {
        openListDemoScreen();
        
        // Completing your TODOs using Allure @Step methods
        verifyElementHidden(scienceSoftLocator, "Science Soft");
        scrollToTargetItem(scienceSoftLocator, "Science Soft");
        verifyElementVisible(scienceSoftLocator, "Science Soft");
    }

    @Story("Framework Exception Handling")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Demonstrate BROKEN status: Intentionally trigger a RuntimeException to show a Yellow status in Allure")
    @Test(description = "Scroll list test (Intentional Broken Demo)")
    public void scrollListTestBrokenDemo() {
        openListDemoScreen();
        verifyElementHidden(scienceSoftLocator, "Science Soft");
        
        // To generate a BROKEN (Yellow) status in Allure, you must throw a RuntimeException 
        // (like NullPointerException, TimeoutException, or WebDriverException). 
        // This tells Allure the environment or framework crashed, unlike an AssertionError 
        // which means the app itself failed a requirement (Red).
        triggerFrameworkCrash();
        
        scrollToTargetItem(scienceSoftLocator, "Science Soft");
    }

    // --- Extracted @Step Methods for Allure ---

    @Step("Navigate to List Demo screen")
    private void openListDemoScreen() {
        waitAndClick(listDemoLocator);
        Assert.assertFalse(driver.findElements(scrollViewLocator).isEmpty(), "'List Demo' screen isn't opened");
    }

    @Step("Assert that '{1}' item is NOT currently displayed on screen")
    private void verifyElementHidden(By locator, String itemName) {
        // Asserting that the list of elements matching the locator is empty
        Assert.assertTrue(driver.findElements(locator).isEmpty(), "'" + itemName + "' item should not be displayed yet");
    }

    @Step("Scroll down the list to find the '{1}' item")
    private void scrollToTargetItem(By locator, String itemName) {
        // Calling the method inherited from BaseAndroidTest
        scrollToElement(locator);
    }

    @Step("Assert that '{1}' item IS currently displayed on screen")
    private void verifyElementVisible(By locator, String itemName) {
        // Asserting that the list of elements matching the locator is NO LONGER empty
        Assert.assertFalse(driver.findElements(locator).isEmpty(), "'" + itemName + "' item should be displayed now");
    }

    @Step("Simulate a fatal Appium/WebDriver crash")
    private void triggerFrameworkCrash() {
        throw new RuntimeException("[INTENTIONAL BROKEN DEMO] Simulated driver crash or timeout occurred during scrolling.");
    }
}