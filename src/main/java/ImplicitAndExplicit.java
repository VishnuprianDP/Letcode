import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class ImplicitAndExplicit {

	@Test
	public  void main() {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
ChromeDriver driver= new ChromeDriver();
Options opt=driver.manage();
Window win=opt.window();
win.maximize();
driver.get("https://letcode.in/edit");
driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);




	}

}
