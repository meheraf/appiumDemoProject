package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EchoBoxTest extends BaseAndroidTest {

    private static final String APPIUM = "Appium";

    private final By echoBoxLocator = By.xpath("//android.view.ViewGroup[@resource-id='Echo Box']");
    private final By messageInputLocator = By.xpath("//android.widget.EditText[@resource-id='messageInput']");
    private final By saveBtnLocator = By.xpath("//android.widget.Button[@resource-id='messageSaveBtn']");
    private final By savedMessageLocator = By.xpath("//android.widget.TextView[@resource-id='savedMessage']");

    @Test
    public void echoBoxTest() {
        waitAndClick(echoBoxLocator);
        Assert.assertFalse(driver.findElements(messageInputLocator).isEmpty(), "'Echo Screen' screen isn't opened");

        //TODO: Tap on "Say something new"
        //TODO: Input "Appium"
        //TODO: Tap "Save"
        //TODO: assert that savedMessage element text equals "Appium"
    }
}
