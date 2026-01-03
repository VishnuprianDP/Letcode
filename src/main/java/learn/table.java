package learn;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
ChromeDriver driver=new ChromeDriver();
driver.get("https://letcode.in/table");
WebElement table= driver.findElementById("shopping");
System.out.println(table);
		  
List <WebElement> rows =  driver.findElementsByXPath("//table[1]//tr[1]");

System.out.println("row data="+rows.size());
List <WebElement> cols =  driver.findElementsByXPath("//table[1]//tr[1]//td[2]");
System.out.println("col data="+cols.size());
String cellvalue = driver.findElementByXPath("//table[1]//tr[3]//td[1]").getText();
System.out.println("cell"+cellvalue);
for (int i=2; i <= rows.size(); i++) {
	for (int j=1; i <= cols.size(); i++) {
		String datas = driver.findElementByXPath("//table[1]//tr["+i+"]//td["+j+"]").getText();
		System.out.println(datas);
		break;
	
	}
}


	}

}
