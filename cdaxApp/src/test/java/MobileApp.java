import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class MobileApp {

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
    public void launchApp() {
        System.out.println("App launched successfully!");

//        System.out.println(driver.getPageSource());


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.EditText)[1]")));
        usernameField.click();

        usernameField.sendKeys("test@gmail.com");

        //android.widget.FrameLayout[@resource-id="android:id/content"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/

        // Wait for and enter password
        WebElement passwordField = driver.findElement(By.xpath("(//android.widget.EditText)[2]"));
        passwordField.click();
        passwordField.sendKeys("Test@123");

        // Optionally click login button if accessible
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Login")));
        loginButton.click();



        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement viewAllBtn = wait1.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//android.widget.Button[@content-desc=\"View All\"]")
                )
        );
        viewAllBtn.click();


//        WebElement assessment = driver.findElement(
//                AppiumBy.androidUIAutomator("new UiSelector().description(\"Take Assessments\\nEvaluate your knowledge and earn certificates\")")
//        );

        WebElement assessment = driver.findElement(
                AppiumBy.androidUIAutomator("new UiSelector().descriptionContains(\"Take Assessments\")")
        );
        assessment.click();
    }

    @Test(priority = 1)
    public void startAssessment(){
        WebElement assessment = driver.findElement(
                By.xpath("//android.widget.Button[@content-desc=\"Start Assessment\"]")
        );
        assessment.click();

        //clicking on assessment test again
        WebElement assessment1 =driver.findElement(
                By.xpath("//android.widget.Button[@content-desc=\"Start Assessment\"]")
        );
        assessment1.click();
    }

    @Test(priority = 2)
    public void AnswerMCQ() throws InterruptedException {

//        WebElement option =  driver.findElement(
//                By.xpath("//android.view.View[@content-desc=\"B. Column\"]")
//        );

        Thread.sleep(3000);
        WebElement assessment2 = driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().description(\"C. Row\"))")
        );
        assessment2.click();

    }

    @Test(priority=3)
    public void NextBtn() {
        WebElement nextBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Next\"]"));
        nextBtn.click();

    }

    @Test(priority = 4)
    public void AnswerNextPreviousBtn() throws InterruptedException {
        //question 2
        WebElement ele1 = driver.findElement(AppiumBy.accessibilityId("C. Navigation"));
        ele1.click();

        WebElement nxtBtn = driver.findElement(AppiumBy.accessibilityId("Next"));
        nxtBtn.click();

        //question 3
//        WebElement ele2 = driver.findElement(AppiumBy.accessibilityId("B. initState()"));
//        ele2.click();


        //By Androiduitomator
        WebElement ele2 = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"B. initState()\")"));
        ele2.click();

        WebElement prevBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Previous\"]"));
        prevBtn.click();

        WebElement nxtBtn1 = driver.findElement(AppiumBy.accessibilityId("Next"));
        nxtBtn1.click();

        WebElement nxtBtn2 = driver.findElement(AppiumBy.accessibilityId("Next"));
        nxtBtn2.click();

        driver.findElement(AppiumBy.accessibilityId("C. Clears cache"));

        WebElement ele3 = driver.findElement(By.xpath("//android.view.View[@content-desc=\"A. Restarts the app\"]"));
        ele3.click();

        WebElement nxtBtn3 = driver.findElement(AppiumBy.accessibilityId("Next"));
        nxtBtn3.click();

        //5th question
        WebElement ele4 = driver.findElement(By.xpath("//android.view.View[@content-desc=\"C. OutlinedButton\"]"));
        ele4.getText();
        ele4.click();

        WebElement nxtBtn4 = driver.findElement(AppiumBy.accessibilityId("Next"));
        nxtBtn4.click();

        //6th question
        WebElement ele5 = driver.findElement(AppiumBy.accessibilityId("B. Option B"));
        ele5.getText();
        ele5.click();

        WebElement nxtBtn5 = driver.findElement(AppiumBy.accessibilityId("Next"));
        nxtBtn5.click();

        //7th question
        WebElement ele6 = driver.findElement(AppiumBy.accessibilityId("D. Option D"));
        System.out.println(ele6.getText());
        ele6.click();

        WebElement nxtBtn6 = driver.findElement(AppiumBy.accessibilityId("Next"));
        nxtBtn6.click();

        //8th question
        WebElement ele7 =  driver.findElement(AppiumBy.accessibilityId("B. Option B"));
        System.out.println(ele7.getText());
        ele7.click();

        WebElement elm = driver.findElement(AppiumBy.accessibilityId("D. Option D"));
        elm.click();

        WebElement nxtBtn7 = driver.findElement(AppiumBy.accessibilityId("Next"));
        nxtBtn7.click();

        //9th question
        WebElement ele8 = driver.findElement(AppiumBy.accessibilityId("C. Option C"));
        ele8.click();

        driver.findElement(AppiumBy.accessibilityId("Next")).click();

        //10th question
        WebElement ele9 = driver.findElement(AppiumBy.accessibilityId("D. Option D"));
        ele9.click();

        //submit assessment
        driver.findElement(AppiumBy.accessibilityId("Submit Assessment")).click();

        //click submit
        driver.findElement(AppiumBy.accessibilityId("Submit")).click();


    }

//    @Test
//    public void verifySubmission() {
//        WebElement successMsg = new WebDriverWait(driver, Duration.ofSeconds(2))
//                .until(ExpectedConditions.visibilityOfElementLocated(
//                ));
//        assert successMsg != null;
//        Assert.assertTrue(successMsg.isDisplayed(), "Assessment submission failed!");
//
//    }

    //if driver runs fail always run
//                        AppiumBy.accessibilityId("Submit")
    @AfterTest(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}



