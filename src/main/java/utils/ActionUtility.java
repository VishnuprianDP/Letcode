
package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ActionUtility {

    WebDriver driver;
    WaitUtility wait;

    // Constructor
    public ActionUtility(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtility(driver);
    }

    // Type / sendKeys
    public void type(By locator, String value) {
        WebElement element = wait.waitForVisibility(locator);
        element.clear();
        element.sendKeys(value);
    }

    // Click
    public void click(By locator) {
        WebElement element = wait.waitForClickable(locator);
        element.click();
    }
}
