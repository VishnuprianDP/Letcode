package learnPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {

	
	WebDriver driver;
	//CONSTRUCTOR
	public loginPage(WebDriver driver){
		this.driver=driver;
	}
	
	//LOCATORS
	By usernameField=By.id("//input[@fdprocessedid='heps2']");
	By passwordField=By.id("//input[@fdprocessedid='r7igja']");
	
	By loginBtn=By.id("////button[@fdprocessedid='h0322']");
	//ACTIONS
	public void enterUsername(String username) {
		driver.findElement(usernameField).sendKeys(username);
	}
	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}
	public void clickLogin() {
		driver.findElement(passwordField).click();
	}
}
