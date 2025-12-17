package LoginWithoutRegistration;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class ModuleTesting {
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

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

    }

    @Test(priority = 1)
    public void LaunchApp() {
        System.out.println("App launched Successfully");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.EditText)[1]")));
        assert usernameField != null;
        usernameField.click();

        usernameField.sendKeys("akash@gmail.com");

        WebElement passwordField = driver.findElement(By.xpath("(//android.widget.EditText)[2]"));
        passwordField.click();
        passwordField.sendKeys("akash@123");

        //login btn
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Login")));
        loginButton.click();

        System.out.println("Logged in Successfully!");

        //main module
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement Module = wait1.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Modules\n" +
                "Tab 3 of 5\"]")));
        Module.click();

        System.out.println("inside main module");

        //Main modules - Modules
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement module1 = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.view.View[@content-desc=\"Module 3\n" +
                "Introduction\"]")));
        module1.click();

        System.out.println("in the sub module");

        WebDriverWait WAIT = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement nxtBtn = wait.until(ExpectedConditions.visibilityOfElementLocated
                (AppiumBy.accessibilityId("Next lesson")));

        assert nxtBtn != null;
        nxtBtn.click();


    }


    @Test(priority = 3)
    public void Assessment() throws IOException {

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement ele1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.view.View[@content-desc=\"Module Assessment\n" +
                "5 questions • 15 min\"]")));
        assert ele1 != null;
        ele1.click();

        System.out.println("you are inside the assement ");

        WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement ans1 = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Option B")));
        ans1.click();

        WebElement ele3 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Next\"]"));
        ele3.click();

        WebElement ans2 = driver.findElement(AppiumBy.accessibilityId("Option C"));
        ans2.click();

        WebElement ele4 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Next\"]"));
        ele4.click();

        WebElement ans3 = driver.findElement(AppiumBy.accessibilityId("Option C"));
        ans3.click();

        WebElement ele5 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Next\"]"));
        ele5.click();

        WebElement ans4 = driver.findElement(AppiumBy.accessibilityId("Option C"));
        ans4.click();

        WebElement ele6 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Next\"]"));
        ele6.click();

        WebElement ans5 = driver.findElement(AppiumBy.accessibilityId("Option B"));
        ans5.click();

        WebElement ele7 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Next\"]"));
        ele7.click();

        WebElement ans6 = driver.findElement(AppiumBy.accessibilityId("Option B"));
        ans6.click();

        WebElement ele8 = driver.findElement(AppiumBy.accessibilityId("Submit"));
        ele8.click();

//        WebElement backToModule = driver.findElement(AppiumBy.accessibilityId("Back to Module"));
//        backToModule.click();


        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(screenshot, new File("C:\\screenshots\\testAssessment.png"));




    }

    @Test(priority = 4)
    public void tearDown() {
        if (driver != null) {
            System.out.println("Driver has to be closed after performing operation!");
            driver.quit(); // end session
        }
    }


}
