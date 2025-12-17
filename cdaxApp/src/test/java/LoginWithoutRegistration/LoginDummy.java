package LoginWithoutRegistration;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class LoginDummy {

    private AndroidDriver driver;
    private WebDriverWait wait;
    private int totalRows;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("Android Device");
        options.setUdid("461d6a81"); // Replace with your actual device ID
        options.setAppPackage("com.cdax.cdax_app");
        options.setAppActivity("com.cdax.cdax_app.MainActivity");
        options.setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Pre-calculate total rows once
        totalRows = ExcelUtils.getRowCount("D:\\ExcelFile\\UserData.xlsx", "userInfo");
    }

    @Test(priority = 1, dataProvider = "loginData")
    public void LaunchApp(String Email, String password, int rowIndex) {
        System.out.println("Testing login with email: " + Email);

        if (Email == null || password == null) {
            System.out.println("Skipping null record...");
            return;
        }

        try {
            WebElement usernameField = driver.findElement(By.xpath(
                    "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View[4]/android.widget.EditText[1]"
            ));
            usernameField.click();
            usernameField.sendKeys(Email);

            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)")
                    )
            );
            assert passwordField != null;
            passwordField.click();
            passwordField.sendKeys(password);

            WebElement loginButton = wait.until(
                    ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Login"))
            );
            assert loginButton != null;
            loginButton.click();
            System.out.println("Login done successfully");

        } catch (Exception e) {
            System.out.println("Login flow failed or skipped: " + e.getMessage());
        }

        // Courses module testing
        WebElement course = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Courses\nTab 2 of 5\"]"));
        course.click();

        WebElement searchBtn = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")"));
        searchBtn.click();
        searchBtn.sendKeys("Java Course");
        searchBtn.sendKeys(Keys.ENTER);

        driver.navigate().back();

        WebElement Home = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Home\nTab 1 of 5\"]"));
        Home.click();

        System.out.println("Back to home-page");

        // Logout
        WebElement logoutBtn = driver.findElement(By.xpath("//android.view.View[@content-desc=\"Show menu\"]"));
        logoutBtn.click();

        WebElement logoutBtn1 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Logout\"]"));
        logoutBtn1.click();

        System.out.println("Logged out for user: " + Email);

        // Mark last record
        if (rowIndex == totalRows - 1) {
            System.out.println("Last record processed. Driver will close in @AfterClass.");
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        Object[][] data = ExcelUtils.readExcelData("D:\\ExcelFile\\UserData.xlsx", "userInfo");
        Object[][] withIndex = new Object[data.length][3];
        for (int i = 0; i < data.length; i++) {
            withIndex[i][0] = data[i][0]; // Email
            withIndex[i][1] = data[i][1]; // Password
            withIndex[i][2] = i;          // Row index
        }
        return withIndex;
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Driver closed after all records.");
        }
    }
}
