package updatedCdaxApk;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import net.bytebuddy.build.Plugin;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class ModuleRouteTesting {

    public AndroidDriver driver;

    @BeforeTest
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("Android Device");
        options.setUdid("461d6a81");
        options.setAppPackage("com.cdax.cdax_app");
        options.setAppActivity("com.cdax.cdax_app.MainActivity");
        options.setNoReset(true);

//        options.setSystemport(8250);
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

    }

    @Test(priority = 0)
    public void LaunchApp() {
        System.out.println("App Launched Successfully!");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement signin = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//android.widget.Button[@content-desc=\"Already a member? Sign in\"]")));
        assert signin != null;
        signin.click();


        WebElement username = driver.findElement(By.xpath(
                "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[4]/android.widget.EditText[1]"));
        username.click();
        username.sendKeys("akash@gmail.com");

        System.out.println("userName is entered: " + username);


        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward();"
        ));

        // Now password field will be visible
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(2));
        WebElement password = wait1.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.EditText)[2]"))
        );
        assert password != null;
        password.click();
        password.sendKeys("akash@123");


        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward();"
        ));

        System.out.println("Pwd is entered : " + password);

        //login Btn
        WebElement loginBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Login\"]"));
        loginBtn.click();

        System.out.println("login done successfully!");

        //ui scrollable
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward();"
        ));

    }

    @Test(priority = 1)
    public void Module() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Module 2
        WebElement module2Card = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//android.view.View[contains(@content-desc,'Module 2')]")
                )
        );
        module2Card.click();

        // Capture opened module title (generic)
        WebElement openedModule = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//android.view.View[contains(@content-desc,'Module')]")
                )
        );

        String actualModule = openedModule.getAttribute("content-desc");

        String expectedModule = "Module 2";

        // ASSERTION (THIS FAILS TEST IF WRONG)
        Assert.assertTrue(
                actualModule.contains(expectedModule),
                " Wrong routing detected! Expected: " + expectedModule +
                        " but opened: " + actualModule
        );

        System.out.println(" Correct routing to " + actualModule);
    }


        @Test(priority = 2)
    public void closeApp(){

        if(driver != null){
            WebElement logout = driver.findElement(By.xpath("//android.view.View[@content-desc=\"AP\"]"));
            logout.click();

            WebElement  logoutBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Logout\"]"));
            logoutBtn.click();

            System.out.println("driver is closed after all the the testcases..");
            System.out.println("sign out the application..!");

        }
    }
}
