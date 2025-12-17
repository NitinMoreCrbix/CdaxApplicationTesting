package updatedCdaxApk;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class loginTest {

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

        System.out.println("userName is entered: "+username);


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

        System.out.println("Pwd is entered : "+password);

        //login Btn
      WebElement loginBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Login\"]"));
      loginBtn.click();

      System.out.println("login done successfully!");

    }

    @Test(priority = 1)
    public void courses() throws IOException {

    WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(10)) ;

    WebElement course = wait1.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().description(\"Courses\n" +
            "Tab 2 of 5\")")));
        assert course != null;
        course.click();





        //click on fluttercourse from courselist
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));

        WebElement flutterCourse = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("0%, Flutter Course\nSubscribe\nLearn Flutter from scratch")));

        assert flutterCourse != null;
        flutterCourse.click();


        //click on flutter course Image

        WebElement FlutterCourseImage = driver.findElement(By.xpath("//android.widget.ImageView"));
        FlutterCourseImage.click();

        //module video
        WebElement obj = driver.findElement(By.xpath("//android.view.View[@content-desc=\"Installing Flutter & Setup\n" +
                "58 min\"]"));

//        String video = "//android.view.View[@content-desc=\"Installing Flutter & Setup\n" +
//                "58 min\"]";

        if(obj.isDisplayed()){
            //print error
            System.out.println("Duration missmatch default duration shown in ui differ from actual video playback duration!!");

            //taking screenshot
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            FileHandler.copy(screenshot, new File("C:\\screenshots\\SolveProblem.png"));
        }

    }
}
//    @Test(priority = 0)
//    public void LaunchApp()  {
//        System.out.println("App Launched Successfully!");
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
//        WebElement signin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.Button[@content-desc=\"Already a member? Sign in\"]")));
//        signin.click();
//
//        WebElement username = driver.findElement(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[4]/android.widget.EditText[1]"));
//        username.click();
//        username.sendKeys("akash@gmail.com");
//
////        Thread.sleep(3000);
//
//        WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(2));
//        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[4]/android.widget.EditText[2]")));
//        password.click();
//        password.sendKeys("akash@123");
//
//
//
////        WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(3));
////        WebElement password = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[4]/android.widget.EditText[2]")));
////        password.click();
////        password.sendKeys("akash@123");
//
//        WebElement login = driver.findElement(AppiumBy.accessibilityId("Login"));
//        login.click();
//
//
//
//    }
//}
