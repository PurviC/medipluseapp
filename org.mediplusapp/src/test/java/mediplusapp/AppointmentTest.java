package mediplusapp;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

public class AppointmentTest extends BaseClass{


	public void loginAsPatient(ExtentTest test) throws Exception {	
		// Test code for creating an appointment

		LoginPage lp = new LoginPage(driver);

		String username = prop.getProperty("patientusername");
		String password = prop.getProperty("patientpassword");
		
		lp.login(username, password);
		test.info("Logged in as: " + username);

        ScreenShotUtil ss = new ScreenShotUtil();
		String path = ss.captureScreenshot("PatientLogin", driver);
		test.addScreenCaptureFromPath(path, "Patient Login Screenshot");

	}

	public HashMap<String, String> bookAppointmentFlow(ExtentTest test) {
		// Test code for viewing an appointment

		DashboardPage dp = new DashboardPage(driver);
		dp.clickToModule("Schedule Appointment");
		test.info("Navigated to Schedule Appointment module");

		ScheduleApp sap = new ScheduleApp(driver);
		Map<String, String> expected= sap.bookAppointment();//select date,time,
		test.info("Expected Appointment: " + expected);
		
		
        // Fetch actual values from UI
		Map<String, String> actual = dp.fetchPatientPortalTable();
		test.info("Actual Appointment from Patient Portal: " + actual);
		
		HashMap<String, String> result = new HashMap<>(); 
		result.put("expectedDoctor", expected.get("doctor")); 
		result.put("actualDoctor", actual.get("doctor")); 
		return result;
	}
     @Test
	public void testScheduleAppointmentView()throws Exception {
		// Test code for viewing an appointment

		ExtentTest test = extent.createTest("testScheduleAppointmentView");
		loginAsPatient(test);

		HashMap<String, String> result = bookAppointmentFlow(test); 
		Assert.assertEquals(result.get("actualDoctor"), result.get("expectedDoctor")); 

	}
     @Test
	public void testScheduleAppointmentCreate() throws Exception {
		// Test code for creating an appointment
		ExtentTest test = extent.createTest("testScheduleAppointment1");
		
		LoginPage lp = new LoginPage(driver); 
		lp.login("iitworkforce", "IITWorkforce1!"); 
		test.info("Logged in with hardcoded credentials");

		HashMap<String, String> result = bookAppointmentFlow(test); 
		Assert.assertEquals(result.get("actualDoctor"), result.get("expectedDoctor"));
	}

}





