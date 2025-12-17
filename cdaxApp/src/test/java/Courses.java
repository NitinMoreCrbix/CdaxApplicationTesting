import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Courses {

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
    public void LaunchApp(){
        System.out.println("App Launched Successfully!");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.EditText)[1]")));
        usernameField.click();

        usernameField.sendKeys("test@gmail.com");

        WebElement passwordField = driver.findElement(By.xpath("(//android.widget.EditText)[2]"));
        passwordField.click();
        passwordField.sendKeys("test@123");

        //login btn
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Login")));
        loginButton.click();

        //redirect into course module
        WebElement Courses = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Courses\n" +
                "Tab 2 of 5\"]"));
        Courses.click();
        //Search courses
        WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(5));
        WebElement searchCourses = wait1.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")")));
        searchCourses.click();
        searchCourses.sendKeys("Python Course");

        searchCourses.sendKeys(Keys.ENTER);

        if(searchCourses.isSelected()){
            System.out.println("Search Courses is operating");
        }
        else{
            System.out.println("Search Courses is not operating!");
        }

        //filter button
        WebElement FilterBtn = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(0)"));
        FilterBtn.click();

        if(FilterBtn.isSelected()){
            System.out.println("FilterBtn is Responsive");
        }
        else{
            System.out.println("FilterBtn is unresponsive");
        }

    }
}
