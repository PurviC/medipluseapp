package mediplusapp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		
	}
	
	public void login(String username, String password) {
		
	driver.findElement(By.name("username")).sendKeys(username);
	driver.findElement(By.name("password")).sendKeys(password);
	driver.findElement(By.name("submit")).click();
	}
	
	public void navigateToModule(String moduleName) {
		driver.findElement(By.xpath("//span[normalize-space()='"+moduleName+"']")).click();
	}
}