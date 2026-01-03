import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class MiniP {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://letcode.in/button");
		driver.manage().window().maximize();
//		WebElement ele= driver.findElementByXPath("//button[contains (@class,\"button is-primary\")][1]");
//		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		File dest=new File("./snaps/img4.png");
//		FileHandler.copy(src,dest);
//		String value=ele.getCssValue("background-color");
//		System.out.println(value); 
		
		
		
		driver.close();
	}}