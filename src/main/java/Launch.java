import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
ChromeDriver driver=new ChromeDriver();
driver.get("https://letcode.in/button");
String url=driver.getCurrentUrl();
System.out.println(url);
driver.findElementsById("home");
driver.navigate().to("https://letcode.in/");
driver.navigate().back();
//color
WebElement clr= driver.findElementById("color");
String newClr= clr.getCssValue("color");
System.out.println(newClr);
//endisb
WebElement enable=driver.findElementById("isDisabled");
boolean enb=enable.isEnabled();
System.out.println(enb);

driver.quit();
	}

	
	
}
