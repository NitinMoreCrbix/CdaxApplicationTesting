import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class RegistrationNLogin {

    public AndroidDriver driver;

    @BeforeTest
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName("Android Device");
        options.setUdid("461d6a81"); // Replace with your actual device ID
        options.setAppPackage("com.cdax.cdax_app");
        options.setAppActivity("com.cdax.cdax_app.MainActivity");
        options.setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

    }

    @Test(priority = 0)
    public void launchApp() throws InterruptedException {
        System.out.println("App launched successfully!");

//        System.out.println(driver.getPageSource());


        //signup
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement signup = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Sign up")));
        signup.click();

//          WebElement  signup =  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Sign up\")"));
//          signup.click();



        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement usernameField = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.EditText)[1]")));
        usernameField.click();

        usernameField.sendKeys("test@gmail.com");

        //android.widget.FrameLayout[@resource-id="android:id/content"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/

        // Wait for and enter password
        WebElement phoneNo = driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View/android.widget.EditText[2]"));
        phoneNo.click();
        phoneNo.sendKeys("9865321230");

        // Optionally click login button if accessible
        WebElement passwordField = driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View[1]/android.widget.EditText[3]"));
        passwordField.click();
        passwordField.sendKeys("Test@123");

        //confirm password
        WebElement confirmPassField = driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View[1]/android.widget.EditText[4]"));
        confirmPassField.click();
        confirmPassField.sendKeys("Test@123");

        Thread.sleep(3000);
        WebElement confirmPWD = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(3)"));
        confirmPWD.click();
        confirmPWD.sendKeys("Test@123");

        //Register
        WebElement registerBtn = driver.findElement(By.xpath("//android.view.View[@content-desc=\"Register\"]"));
        registerBtn.click();





    }


    }

