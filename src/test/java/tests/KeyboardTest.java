package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeyboardTest extends BaseAndroidTest {

    private final By echoBoxLocator = By.xpath("//android.view.ViewGroup[@resource-id='Echo Box']");
    private final By messageInputLocator = By.xpath("//android.widget.EditText[@resource-id='messageInput']");

    @Test
    public void hideKeyboardTest() {
        waitAndClick(echoBoxLocator);
        Assert.assertFalse(driver.findElements(messageInputLocator).isEmpty(), "'Echo Screen' screen isn't opened");

        //TODO: Tap on "Say something new"
        //TODO: assert keyboard is shown
        //TODO: hide keyboard
        //TODO: assert keyboard is hidden
    }

    @Test
    public void pressKeyboardEnterTest() {
        waitAndClick(echoBoxLocator);
        Assert.assertFalse(driver.findElements(messageInputLocator).isEmpty(), "'Echo Screen' screen isn't opened");

        //TODO: Tap on "Say something new"
        //TODO: assert keyboard is shown
        //TODO: press enter
        //TODO: assert keyboard is hidden
    }
}
