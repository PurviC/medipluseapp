package mediplusapp;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
	
	private WebDriver driver; 
	
	public DashboardPage(WebDriver driver) { 
		
		this.driver = driver; 
		
	}
	
	public void clickToModule(String moduleName) {
		
		//+ moduleName + → insert variable value,You write one reusable method:
		driver.findElement(org.openqa.selenium.By.xpath("//span[normalize-space()='"+moduleName+"']")).click();
	}

	public Map<String, String> fetchPatientPortalTable() {

	    Map<String, String> actual = new HashMap<>();
	    String baseXpath = "//table[@class='table']/tbody/tr[1]/td[";

	    actual.put("doctor", driver.findElement(By.xpath(baseXpath + "4]")).getText());
	    actual.put("time",   driver.findElement(By.xpath(baseXpath + "2]")).getText());
	    actual.put("date",   driver.findElement(By.xpath(baseXpath + "1]")).getText());
	    actual.put("sym",    driver.findElement(By.xpath(baseXpath + "3]")).getText());

	    return actual;
	}

	


}
