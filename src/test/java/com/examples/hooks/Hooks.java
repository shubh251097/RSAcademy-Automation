package com.examples.hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	public static WebDriver driver;

	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println("Browser opened with valid url");
	}

	@After
	public void tearDown() {
		if (driver != null) {
			driver.quit();

			System.out.println("Browser Closed");
		}
	}
}
