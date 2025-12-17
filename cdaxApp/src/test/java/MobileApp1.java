import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class MobileApp1 {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeTest
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android Device");
        options.setUdid("461d6a81"); // replace with your device ID
        options.setAppPackage("com.cdax.cdax_app");
        options.setAppActivity("com.cdax.cdax_app.MainActivity");
        options.setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test(dataProvider = "userData", dataProviderClass = DataProviders.class)
    public void launchApp(String email, String password) {
        System.out.println("Testing login with: " + email);

        try {
            // Use stable locators (replace with resource-id if available via Appium Inspector)
            WebElement usernameField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)")
                    )
            );
            usernameField.sendKeys(email);

            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)")
                    )
            );
            passwordField.sendKeys(password);

            WebElement loginButton = wait.until(
                    ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Login"))
            );
            loginButton.click();

        } catch (Exception e) {
            System.out.println("Login flow failed or skipped: " + e.getMessage());
        }
    }

    @Test(dataProvider = "userData", dataProviderClass = DataProviders.class, dependsOnMethods = "launchApp")
    public void loginAndStartAssessment(String email, String password) {
        System.out.println("Continuing assessment flow for: " + email);

        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
            ));

            WebElement viewAllBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator("new UiSelector().description(\"View All\")")
                    )
            );
            viewAllBtn.click();

            WebElement assessment = driver.findElement(
                    AppiumBy.androidUIAutomator("new UiSelector().descriptionContains(\"Take Assessments\")")
            );
            assessment.click();

        } catch (Exception e) {
            System.out.println("Assessment flow failed: " + e.getMessage());
        }
    }

    @AfterTest(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
