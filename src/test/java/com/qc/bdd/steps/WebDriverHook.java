package com.qc.bdd.steps;

import java.io.IOException;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;

public class WebDriverHook {

	private static DriverManager driverManager = new DriverManager();
	
	@BeforeAll
	public static void doSetup() throws IOException {
		DriverManager.getDriver();
	}
	
	@AfterAll
	public static void closeBrowser() {
		driverManager.tearDown();
	}
}
