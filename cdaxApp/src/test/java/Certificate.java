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

public class Certificate {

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

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.EditText)[1]")));
        assert usernameField != null;
        usernameField.click();

        usernameField.sendKeys("test@gmail.com");

        WebElement passwordField = driver.findElement(By.xpath("(//android.widget.EditText)[2]"));
        passwordField.click();
        passwordField.sendKeys("test@123");

        //login btn
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Login")));
        loginButton.click();


        //main module
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement Module = wait1.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Modules\n" +
                "Tab 3 of 5\"]")));
        Module.click();

        //Main modules - Modules
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement module1 = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.view.View[@content-desc=\"Module 3\n" +
                "Introduction\"]")));
        module1.click();

        WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement backBtn = wait3.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)")));

//        WebElement backBtn = driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Back\"]"));
        backBtn.click();
    }

        @Test(priority = 2)
        public void Enrollment(){
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement certBtn = wait.until(ExpectedConditions
                    .elementToBeClickable(By.xpath("//android.widget.Button[@content-desc='View Certificate']")));



            if(certBtn.isEnabled()){
                System.out.println("view certification is responsive without enrollement for the course");
            }

        }

        @Test(priority = 3)
        public void takeAssessment(){

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement Assessment = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.Button[@content-desc=\"Take Assessment\"]")));

        if(Assessment.isEnabled()){

            System.out.println("Take Assessment Button is enable without enrollement into the course");

        }
        }
        @Test(priority = 4)
        public void solveProblem(){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement solve = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.Button[@content-desc=\"Solve Problem\"]")));

//        WebElement solve = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Solve Problem\"]"));
        if(solve.isEnabled()){
            System.out.println("solve Button is enable without enrollment into the course");
        }
        }

}
