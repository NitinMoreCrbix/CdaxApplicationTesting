package LoginWithoutRegistration;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.*;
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

public class Courses1 {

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

    @Test(priority = 0)
    public void LaunchApp() throws IOException {
        System.out.println("App Launched Successfully!");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.EditText)[1]")));
        usernameField.click();

        usernameField.sendKeys("akash@gmail.com");

        //Password-Field
        WebElement passwordField = driver.findElement(By.xpath("(//android.widget.EditText)[2]"));
        passwordField.click();
        passwordField.sendKeys("akash@123");

        //scrolling
//        driver.findElement(AppiumBy.androidUIAutomator("\"new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\\\"Target Element\\\"))\");\n"));

        //login btn
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Login")));
        loginButton.click();

        WebDriverWait Courses = new WebDriverWait(driver, Duration.ofSeconds(3));
        Courses.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.Button[@content-desc=\"Courses\n" +
                "Tab 2 of 5\"]"))).click();

        //clicking on flutter course
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        WebElement flutterCourse = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"0%, Flutter Course\n" +
                "Subscribe\n" +
                "Learn Flutter from scratch\")"));
        flutterCourse.click();

        System.out.println("You are now in Flutter course");
//        System.out.println("Course Name: " + "Flutter Course");

        System.out.println("Test started with SolveProblem Data: solve problem/code challenge..");

        //solve problem
        WebElement SolveProblem = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Solve Problem\"]"));

        SolveProblem.click();

        //capturing screenshot and adding in the local system directory
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(screenshot, new File("C:\\screenshots\\SolveProblem.png"));

    }

    //code challenge
    @Test(priority=1)
    public void code() throws IOException {
        System.out.println("query about to write code in compiler");
        int num=1;

        if(num!=0){
//            driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(5)")).click();
            driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Dart\"]")).click();

            driver.findElement(AppiumBy.accessibilityId("Python")).click();

            //sharing the code in the compiler
//            WebElement compiler =  driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")"));
           WebElement Compiler = driver.findElement(By.xpath("//android.widget.EditText"));
           Compiler.click();
           Compiler.sendKeys("printf(1)");



           //run code in compiler
            WebElement runCode = driver.findElement(AppiumBy.accessibilityId("Run Code"));

            runCode.click();

            //taking ss for running code
            //capturing screenshot and adding in the local system directory
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(screenshot, new File("C:\\screenshots\\SolveProblem.png"));

            WebElement submitBtn = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Submit\")"));
            submitBtn.click();



            //send the code inside compiler
//            System.out.println("printf(1)");
        }

    }


    //closing the driver
    @Test(priority = 2)
    public void closeDriver(){
        if(driver!=null){
            System.out.println("Driver has to be closed after performing operation!");
            driver.quit();
        }
    }

}
