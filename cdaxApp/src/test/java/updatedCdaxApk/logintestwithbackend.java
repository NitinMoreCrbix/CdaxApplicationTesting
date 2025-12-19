//package updatedCdaxApk;
//
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.http.ResponseEntity;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//import userDto.User;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//import java.time.Duration;
//
//public class loginTest2 {
//
//    public AndroidDriver driver;
//    private String email;
//    private String password;
//
//    @BeforeTest
//    public void setUp() throws MalformedURLException {
//        // Call backend login API to get user details
//        RestTemplate restTemplate = new RestTemplate();
//
//        User loginRequest = new User();
//        loginRequest.setEmail("akash@gmail.com");
//        loginRequest.setPassword("akash@123");
//
//        ResponseEntity<LoginResponse> response = restTemplate.postForEntity(
//                "http://localhost:8080/api/auth/login",
//                loginRequest,
//                LoginResponse.class
//        );
//
//        if (response.getBody() != null && response.getBody().isSuccess()) {
//            email = response.getBody().getUser().getEmail();
//            password = response.getBody().getUser().getPassword();
//        } else {
//            throw new RuntimeException("Backend login failed: " + response.getBody().getMessage());
//        }
//
//        UiAutomator2Options options = new UiAutomator2Options();
//        options.setPlatformName("Android");
//        options.setDeviceName("Android Device");
//        options.setUdid("461d6a81");
//        options.setAppPackage("com.cdax.cdax_app");
//        options.setAppActivity("com.cdax.cdax_app.MainActivity");
//        options.setNoReset(true);
//
//        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
//    }
//
//    @Test(priority = 0)
//    public void LaunchApp() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        WebElement signin = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//android.widget.Button[@content-desc=\"Already a member? Sign in\"]")));
//        signin.click();
//
//        WebElement username = driver.findElement(By.xpath("(//android.widget.EditText)[1]"));
//        username.sendKeys(email);
//
//        WebElement passwordField = driver.findElement(By.xpath("(//android.widget.EditText)[2]"));
//        passwordField.sendKeys(password);
//
//        driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Login\"]")).click();
//    }
//}
