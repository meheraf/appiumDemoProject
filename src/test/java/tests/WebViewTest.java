package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebViewTest extends BaseAndroidTest {

    private static final String URL = "https://appiumpro.com";

    private final By webViewLocator = By.xpath("//android.view.ViewGroup[@resource-id='Webview Demo']");
    private final By inputLocator = By.xpath("//android.widget.EditText[@resource-id='urlInput']");
    private final By goBtnLocator = By.xpath("//android.widget.Button[@resource-id='navigateBtn']");
    private final By appiumLogoLocator = By.xpath("//*[contains(@class, 'mainLogo')]");

    @Test
    public void webViewTest() {
        waitAndClick(webViewLocator);
        Assert.assertFalse(driver.findElements(inputLocator).isEmpty(), "'Webview' screen isn't opened");

        driver.findElement(inputLocator).sendKeys(URL);
        driver.findElement(goBtnLocator).click();

        String webViewContextName = getFirstWebViewContext();
        //TODO: switch to web view
        //TODO: assert that appium logo is displayed
    }

    private String getFirstWebViewContext() {
        return driver.getContextHandles().stream().filter(context -> !context.equals("NATIVE_APP"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("There is no web view context"));
    }
}
