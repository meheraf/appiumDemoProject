package tests;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import io.qameta.allure.model.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("TheApp Mobile Application")
@Feature("WebView Integration")
public class WebViewTest extends BaseAndroidTest {

    private static final String URL = "https://appiumpro.com";

    private final By webViewLocator = By.xpath("//android.view.ViewGroup[@resource-id='Webview Demo']");
    private final By inputLocator = By.xpath("//android.widget.EditText[@resource-id='urlInput']");
    private final By goBtnLocator = By.xpath("//android.widget.Button[@resource-id='navigateBtn']");
    private final By appiumLogoLocator = By.xpath("//*[contains(@class, 'mainLogo')]");
    private final By homeScreenLocator = By.xpath("//android.widget.TextView[@text=\"TheApp\"]");

    // Returns to the home screen before each test starts, using the logic from your LoginTest
    @BeforeMethod 
    public void returnToHomeScreen() {
        int maxAttempts = 5;
        int attempt = 0;
        while (driver.findElements(homeScreenLocator).isEmpty() && attempt < maxAttempts) {
            driver.navigate().back();
            attempt++;
        }
    }

    @Story("Navigate and verify WebView content")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that the application successfully switches from Native to Web context and renders the Appium website")
    @Test(description = "Valid WebView rendering test")
    public void webViewTest() {
        openWebViewScreen();
        navigateUrl(URL);

        String webViewContextName = getFirstWebViewContext();
        
        try {
            // Completing the TODO: switch to web view
            switchToContext(webViewContextName);
            // Completing the TODO: assert that appium logo is displayed
            verifyAppiumLogo();
        } finally {
            // CRITICAL: You must switch back to the NATIVE_APP context inside a finally block. 
            // If the web assertion fails and you don't switch back, TestNG's @AfterMethod teardown 
            // and subsequent tests will crash because they will try to find native elements inside Chrome.
            switchToContext("NATIVE_APP");
        }
    }

    @Story("Skipped Execution Demo")
    @Severity(SeverityLevel.MINOR)
    @Description("Demonstrate SKIPPED status: Throwing a TestNG SkipException creates a Grey status in Allure")
    @Test(description = "Skipped test demo")
    public void webViewTestSkippedDemo() {
        // A SkipException immediately halts execution. Allure catches it and assigns the Grey "Skipped" status.
        throw new SkipException("[INTENTIONAL SKIPPED DEMO] Skipping WebView test due to simulated missing network connection.");
    }

    // --- Extracted @Step Methods for Allure ---

    @Step("Navigate to Webview Demo screen")
    private void openWebViewScreen() {
        waitAndClick(webViewLocator);
        Assert.assertFalse(driver.findElements(inputLocator).isEmpty(), "'Webview' screen isn't opened");
    }

    @Step("Enter URL '{0}' and tap navigate button")
    private void navigateUrl(String targetUrl) {
        driver.findElement(inputLocator).sendKeys(targetUrl);
        driver.findElement(goBtnLocator).click();
    }

    @Step("Find the first available WebView context ID")
    private String getFirstWebViewContext() {
        return driver.getContextHandles().stream()
                .filter(context -> !context.equals("NATIVE_APP"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("There is no web view context available"));
    }

    @Step("Switch driver context to '{0}'")
    private void switchToContext(String contextName) {
        driver.context(contextName);
    }

    @Step("Verify the Appium logo is displayed inside the WebView")
    private void verifyAppiumLogo() {
        // Wait for the web page to load the DOM element before asserting
        wait.until(ExpectedConditions.presenceOfElementLocated(appiumLogoLocator));
        Assert.assertFalse(driver.findElements(appiumLogoLocator).isEmpty(), "Appium logo is not displayed in the web view");
    }
}