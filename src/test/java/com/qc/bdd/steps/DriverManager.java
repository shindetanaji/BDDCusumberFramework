package com.qc.bdd.steps;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.qc.bdd.utils.TestUtils;

public class DriverManager {

	private static WebDriver driver;
	static TestUtils test = new TestUtils();
	static Properties prop;

	public static WebDriver getDriver() {
		if (driver == null) {
			try {
				prop = test.readProp();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (prop.getProperty("browser").equals("chrome")) {
				driver = new ChromeDriver();
			} else if (prop.getProperty("browser").equals("edge")) {
				driver = new EdgeDriver();
			} else {
				driver = new FirefoxDriver();
			}
			driver.manage().window().maximize();
			driver.get(prop.getProperty("siteUrl"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		return driver;
	}

	public void tearDown() {
		driver.close();
	}
}
