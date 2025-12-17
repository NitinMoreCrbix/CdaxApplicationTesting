import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class DataProviders {

    @DataProvider(name = "userData")
    public Object[][] getUserData() throws Exception {
        String filePath = "src/test/java/UserData.xlsx";
        List<String[]> users = ExcelUtils.getUserData("D:\\Downloads\\MobileAppTesting\\cdaxApp\\src\\test\\resources\\UserData.xlsx", "userInfo");

        Object[][] data = new Object[users.size()][2];
        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i)[0]; // email
            data[i][1] = users.get(i)[1]; // password
        }
        return data;
    }
}
