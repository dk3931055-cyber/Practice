package com.omrBranch;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Execution3 {
	
	WebDriver driver;

	@Parameters("browser")
	@BeforeClass

	public void setUp(String browserName) {

		switch (browserName) {
		case "Chrome":  driver = new ChromeDriver();

		break;

		case "Edge" : driver = new EdgeDriver();

		break;


		case "Firefox" : driver = new FirefoxDriver();

		break;


		default:
			
		System.out.println("Invalid Browser");
			break;
		}


		driver.manage().window().maximize();
		
		driver.get("https://www.omrbranch.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		
	}


	@Parameters({"username","password"})
	@Test
	public void login(String user, String pass) {
		
		WebElement username = driver.findElement(By.id("email"));
		
		username.sendKeys(user);
		
		
		WebElement password = driver.findElement(By.id("pass"));
		
		password.sendKeys(pass);

		
	}
	
	


}
