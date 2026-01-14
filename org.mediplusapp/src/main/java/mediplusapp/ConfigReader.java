package mediplusapp;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

	public static Properties loadProperties(String fileName) throws IOException {
	    Properties prop = new Properties();
	    try (InputStream is = new FileInputStream("src/test/resources/" + fileName)) {
	        prop.load(is);
	    }
	    return prop;
	}

}