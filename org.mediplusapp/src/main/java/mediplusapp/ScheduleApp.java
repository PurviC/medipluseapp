package mediplusapp;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.mediplusapp.util.FutureDate;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScheduleApp {

	WebDriver driver;


	public ScheduleApp(WebDriver driver) {
		this.driver = driver;
		
	}

	public Map<String , String> bookAppointment() {
		Map<String, String> expected = new HashMap<>(); 
		expected.put("doctor", "Chralie");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		// Step 1: Navigate to Schedule Appointment 
		wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//span[normalize-space()='Schedule Appointment']"))).click();
			
			// Step 2: Create new appointment
		wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//input[@value='Create new appointment']"))) .click();
			
			// Step 3: Select Doctor Dr.Chralie from the list
			String doctorXpath = "//h4[contains(text(),'Chralie')]/following::p[text()='Description:Neurology']/following::button[1]"; 
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath(doctorXpath))).click();


			// Step 5: Select Date
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("myframe"));
			
			// Step 5: Select Date 
			wait.until(ExpectedConditions.elementToBeClickable(By.id("datepicker"))).click();
			
			// Calculate expected date 
			String expectedDate = FutureDate.getFutureDate(30, "MMMMM/d/yyyy"); 
			String[] arr = expectedDate.split("/"); 
			String expectedMonth = arr[0]; 
			String expectedDay = arr[1]; 
			String expectedYear = arr[2]; 
			// Read current date picker values 
			String actualYear = driver.findElement(By.className("ui-datepicker-year")).getText(); 
			String actualMonth = driver.findElement(By.className("ui-datepicker-month")).getText(); 
			
			// Navigate to correct year 
			while (!expectedYear.equals(actualYear)) 
			{ driver.findElement(By.xpath("//span[text()='Next']")).click(); 
			actualYear = driver.findElement(By.className("ui-datepicker-year")).getText(); 
			} 
			// Navigate to correct month 
			while (!expectedMonth.equals(actualMonth)) 
			{ 
				driver.findElement(By.xpath("//span[text()='Next']")).click(); 
			actualMonth = driver.findElement(By.className("ui-datepicker-month")).getText(); 
			} 
			// Select the day 
			driver.findElement(By.linkText(expectedDay)).click(); 
		
		 // Step 6: Wait for time dropdown
			wait.until(ExpectedConditions.elementToBeClickable(By.id("time")));
			Select timeSelect = new Select(driver.findElement(By.id("time")));
			timeSelect.selectByVisibleText("10Am"); 
			expected.put("time", timeSelect.getFirstSelectedOption().getText());

			// Step 7: Enter Symptoms
			driver.findElement(By.id("ChangeHeatName")).click();
			driver.switchTo().defaultContent();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sym"))).sendKeys("Feeling pain in the knee");
			expected.put("sym", driver.findElement(By.id("sym")).getDomProperty("value"));

			// Step 8: Submit 
			wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//input[@value='Submit']"))) .click();
		return expected;
	
		
	}



}