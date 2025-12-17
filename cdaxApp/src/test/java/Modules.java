import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import net.bytebuddy.pool.TypePool;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;


public class Modules {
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
        assert loginButton != null;
        loginButton.click();

        System.out.println("Logged in Successfully!");

        //main module
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement Module = wait1.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Modules\n" +
                "Tab 3 of 5\"]")));
        assert Module != null;
        Module.click();

        //Main modules - Modules
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement module1 = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.view.View[@content-desc=\"Module 3\n" +
                "Introduction\"]")));
        assert module1 != null;
        module1.click();


//        WebElement backBtn = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)"));
//        backBtn.click();

        //back Btn
//        WebDriverWait wait3 = new WebDriverWait(driver,Duration.ofSeconds(5));
//        WebElement BackBtn = driver.findElement(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.Button"));
//        BackBtn.click();

//        WebElement backBtn = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)"));
//
//        backBtn.click();
//        driver.implicitly_wait(10);


//        driver.navigate().forward();

        WebDriverWait WAIT = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement nxtBtn = wait.until(ExpectedConditions.visibilityOfElementLocated
                (AppiumBy.accessibilityId("Next lesson")));

        assert nxtBtn != null;
        nxtBtn.click();


//        WebElement nextBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Next lesson\"]"));
//        nextBtn.click();
//        if(driver!=null){
//            driver.close();
//        }

    }

//    @Test(priority = 2)
//    public void tearDown(){
//        if(driver != null){
//            System.out.println("driver has to be close after performing operation!");
//            driver.quit();
//        }

    @Test(priority = 3)
    public void Assessment() {

        System.out.println("Attempting Moc Question..");


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ele1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.view.View[@content-desc=\"Module Assessment\n" +
                "5 questions • 15 min\"]")));
//        assert ele1 != null;
        ele1.click();

//        if(ele1 == null){
//            System.out.println("Element is empty means Assessment is empty!!");
//
//            driver.quit();
//        }
        //WebElement test = driver.findElement(By.xpath("//android.view.View[@content-desc=\"Module Assessment\n" +
        //        "5 questions • 15 min\"]"));
//        test.click();


//        WebElement ele2 = driver.findElement(By.xpath("//android.view.View[@content-desc=\"Option B\"]/android.widget.RadioButton"));
//        ele2.click();
        //question 1
        WebElement ele2 = driver.findElement(By.xpath("//android.view.View[@content-desc=\"Option C\"]/android.widget.RadioButton"));
        ele2.click();

        WebElement ele3 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Next\"]"));
        ele3.click();


    }

    @Test(priority = 4)
    public void tearDown() {
        if (driver != null) {
            System.out.println("Driver has to be closed after performing operation!");
            driver.quit(); // end session
        }
    }
}

