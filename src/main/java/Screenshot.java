import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class Screenshot {
@Test
	public  void screen() throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
ChromeDriver driver= new ChromeDriver();
driver.get("https://letcode.in/");
File frstSrc= driver.getScreenshotAs(OutputType.FILE);
File dest=new File("./snaps/img1.png");
FileHandler.copy(frstSrc, dest);
driver.get("https://letcode.in/button");
WebElement ele = driver.findElementById("home");
File secRc= ele.getScreenshotAs(OutputType.FILE);
File eledest=new File("./snaps/img2.png");
 FileHandler.copy(secRc, eledest);
 

driver.quit();

	}

}
