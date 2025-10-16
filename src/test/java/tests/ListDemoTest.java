package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ListDemoTest extends BaseAndroidTest {

    private final By listDemoLocator = By.xpath("//android.view.ViewGroup[@resource-id='List Demo']");
    private final By scrollViewLocator = By.className("android.widget.ScrollView");
    private final By scienceSoftLocator = By.xpath("//android.view.ViewGroup[@resource-id='ScienceSoft']");

    @Test
    public void scrollListTest() {
        waitAndClick(listDemoLocator);
        Assert.assertFalse(driver.findElements(scrollViewLocator).isEmpty(), "'List Demo' screen isn't opened");
        //TODO: assert 'Science Soft' item isn't displayed

        //TODO: scroll to 'Science Soft' item using method from base class
        //TODO: assert 'Science Soft' item is displayed
    }
}
