package pomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import learnPOM.loginPage;

public class loginTest {
WebDriver driver;

@BeforeMethod
public void setup() {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://letcode.in/login");
}

@AfterMethod
public void teardown() {
    driver.quit();
}

// ------------------ DATA PROVIDER ------------------
@DataProvider(name = "loginData")
public Object[][] loginDataProvider() {
    return new Object[][] {
        {"mor_2314", "83r5^_"}
    }; 
}

// ------------------ TEST USING DATA PROVIDER ------------------
@Test(dataProvider = "loginData")
public void testValidLogin(String username, String password) {

    loginPage lp = new loginPage(driver);

    lp.enterUsername(username);
    lp.enterPassword(password);
    lp.clickLogin();

    // ASSERTIONS WILL BE ADDED NEXT
}
}

