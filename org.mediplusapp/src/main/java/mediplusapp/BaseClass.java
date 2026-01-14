package mediplusapp;


	import java.io.IOException;
import java.time.Duration;
	import java.util.Properties;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.testng.annotations.*;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class BaseClass {

	    protected WebDriver driver;
	    protected Properties prop;
	    protected ExtentReports extent;

	    private String browserType;
	    private String environment;

	    @BeforeSuite
	    public void initReport() {
	        String reportPath = System.getProperty("user.dir") + "/reports/mediplusapp_report.html";
	        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

	        extent = new ExtentReports();
	        extent.attachReporter(spark);

	        System.out.println("Extent Report initialized");
	    }

	    @BeforeTest
	    public void loadConfig() throws IOException {
	        prop = ConfigReader.loadProperties("mediplusapp_global.properties");

	        browserType = prop.getProperty("browser", "chrome");
	        environment = prop.getProperty("environment", "qa");

	        if (environment.equalsIgnoreCase("qa")) {
	            prop.putAll(ConfigReader.loadProperties("mediplusapp_qa.properties"));
	            
	        } else if (environment.equalsIgnoreCase("dev")) {
	            prop.putAll(ConfigReader.loadProperties("mediplusapp_dev.properties"));
	        }

	        System.out.println("Config loaded for environment: " + environment);
	    }

	    @BeforeClass
	    public void setupDriver() throws InterruptedException {

	        switch (browserType.toLowerCase()) {
	            case "chrome":
	                driver = new ChromeDriver();
	                break;

	            case "edge":
	                driver = new EdgeDriver();
	                break;

	            default:
	                throw new RuntimeException("Unsupported browser: " + browserType);
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get(prop.getProperty("baseUrl"));
	        Thread.sleep(1000);
	        System.out.println("Application launched");
	    }

	    @AfterClass
	    public void closeBrowser() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }

	    @AfterSuite
	    public void flushReport() {
	        if (extent != null) {
	            extent.flush();
	        }
	        System.out.println("Extent Report flushed");
	    }
	}


