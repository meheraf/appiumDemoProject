package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.List;

public class BaseAndroidTest {

    protected static final String IP_ADDRESS = "127.0.0.1";
    protected static final int PORT = 4723;
    protected static final int MAX_WAIT = 10;
    private static final int DEFAULT_SWIPE_TIMEOUT = 500;
    public static final String APP_ID = "com.appiumpro.the_app";
    //TODO: set device id
    private static final String UDID = "";

    private AppiumDriverLocalService service;
    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void beforeClass() {
        service = new AppiumServiceBuilder()
                .withIPAddress(IP_ADDRESS)
                .usingPort(PORT)
                .withArgument(() -> "--allow-insecure", "*:chromedriver_autodownload")
                .build();
        service.start();

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Device")
                .setUdid(UDID)
                .noReset()
                .setAppPackage(APP_ID)
                .eventTimings();
        options.setCapability("appium:chromedriverAutodownload", true);
        driver = new AndroidDriver(service.getUrl(), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(MAX_WAIT));
    }

    @AfterMethod
    public void afterMethod() {
        //TODO: add the logic to shut down application
        driver.terminateApp(APP_ID);
        if (driver != null) {
            driver.quit();
        }
        if (service != null) {
            service.stop();
        }
    }

    protected void waitAndClick(By locator) {
        //TODO: wait for element clickable
        //TODO: click the element
    }

    protected void scrollToElement(By childLocator) {
        Point scrollUpStartPoint = getCenterPointWithHorizontalOffset(0.8);
        Point scrollUpEndPoint = getCenterPointWithHorizontalOffset(0.2);

        int numberOfRetries = 10;
        while (numberOfRetries-- > 0 && driver.findElements(childLocator).isEmpty()) {
            swipeByCoordinates(scrollUpStartPoint, scrollUpEndPoint);
        }
    }

    private Point getCenterPointWithHorizontalOffset(double horizontalOffset) {
        Dimension screenSize = driver.manage().window().getSize();
        return new Point(
                screenSize.getWidth() / 2,
                (int) (screenSize.getHeight() * horizontalOffset)
        );
    }

    private void swipeByCoordinates(Point startPoint, Point endPoint) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipeRight = new Sequence(finger, 0)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startPoint.getX(), startPoint.getY()))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(DEFAULT_SWIPE_TIMEOUT), PointerInput.Origin.viewport(), endPoint.getX(), endPoint.getY()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(swipeRight));
    }
}