package mediplusapp;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShotUtil {
	
	public String captureScreenshot(String screenshotName, WebDriver driver) throws Exception {

	    System.out.println("Screenshot captured: " + screenshotName);

	    // Take screenshot directly as a File
	    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	    // Destination path
	    String destPath = System.getProperty("user.dir") + "/screenshots/" + screenshotName + ".png";
	    File dest = new File(destPath);

	    // Copy file
	    FileUtils.copyFile(src, dest);

	    return destPath;
	}


}
