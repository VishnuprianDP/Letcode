import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandlingClass {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
    
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

//        driver.get("https://www.leafground.com/window.xhtml");
//
//        // Step 1: Store parent window
//        String parentWindow = driver.getWindowHandle();
//
//        // Step 2: Click button that opens new tab
//        driver.findElement(By.xpath("//span[text()='Open']")).click();
//
//        // Step 3: Get all window handles
//        Set<String> windows = driver.getWindowHandles();
//
//        // Step 4: Identify child window
//        for(String w : windows) {
//            if(!w.equals(parentWindow)) {
//                driver.switchTo().window(w);
//                break;
//            }
//        }
//
//        // Step 5: Perform action in child window
//        System.out.println("Child Title: " + driver.getTitle());
//
//        // Step 6: Close child window
//        driver.close();
//
//        // Step 7: Switch back to parent
//        driver.switchTo().window(parentWindow);
//
//        System.out.println("Back to Parent Title: " + driver.getTitle());
        driver.get("https://letcode.in/window");
        String firstWindow= driver.getWindowHandle();
        System.out.println(firstWindow);
          driver.findElementById("home").click();
         Set<String> window=driver.getWindowHandles();
         for(String sw : window) {
        	 if(!sw.equals(firstWindow));
        	 driver.switchTo().window(sw);
        	 System.out.println(sw);
         }
         driver.close();
         driver.switchTo().window(firstWindow);
         driver.close();
    }
}
