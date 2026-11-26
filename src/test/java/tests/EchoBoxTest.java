package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EchoBoxTest extends BaseAndroidTest {

    private static final String APPIUM = "Appium";

    private final By echoBoxLocator = By.xpath("//android.view.ViewGroup[@resource-id='Echo Box']");
    private final By messageInputLocator = By.xpath("//android.widget.EditText[@resource-id='messageInput']");
    private final By saveBtnLocator = By.xpath("//android.widget.Button[@resource-id='messageSaveBtn']");
    private final By savedMessageLocator = By.xpath("//android.widget.TextView[@resource-id='savedMessage']");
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
    @Test
    public void echoBoxTest() {
        waitAndClick(echoBoxLocator);
        Assert.assertFalse(driver.findElements(messageInputLocator).isEmpty(), "'Echo Screen' screen isn't opened");

        //TODO: Tap on "Say something new"
        WebElement messageInput = driver.findElement(messageInputLocator);
        messageInput.click();
        //TODO: Input "Appium"
        messageInput.sendKeys(APPIUM);
        //TODO: Tap "Save"
        driver.findElement(saveBtnLocator).click();
        //TODO: assert that savedMessage element text equals "Appium"
        String savedMessage = driver.findElement(savedMessageLocator).getText();
        Assert.assertEquals(savedMessage, APPIUM, "Saved message doesn't match the input");
    }
    @AfterMethod
    public void backToHome() {
         int maxAttempts = 5;
        int attempt = 0;
        while (driver.findElements(homeScreenLocator).isEmpty() && attempt < maxAttempts) {
            driver.navigate().back();
            attempt++;
        }
    }
}
