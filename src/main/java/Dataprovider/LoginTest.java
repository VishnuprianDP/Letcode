package Dataprovider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {

    @Test(dataProvider = "loginData", dataProviderClass = DataProviders.class)
    public void loginTest(String username, String password) {
    	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.tes.com/authn/sign-in?rtn=https%3A%2F%2Fwww.tes.com%2Fmagazine&omitName=true&regUrl=https%3A%2F%2Fwww.tes.com%2Fmagazine&appId=0bf8ffca-6026-41a0-b1a0-24350ef7c13d");

        driver.findElement(By.xpath("(//input[@class='tds-control'])[1]")).sendKeys(username);
        driver.findElement(By.id("auth-password")).sendKeys(password);
        driver.findElement(By.id("sign-in-button")).click();
     
      
        driver.quit();
    }
    
}
