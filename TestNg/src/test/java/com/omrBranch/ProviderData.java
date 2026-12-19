package com.omrBranch;

import org.testng.Assert;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ProviderData {

	WebDriver driver;
	String correctUserName = "dk3931055@gmail.com";
	String correctPassword = "Dinesh@123";

	@Parameters("browser")
	@BeforeMethod

	public void setup(String browserName) {

		switch (browserName) {
		case "Chrome":  driver = new ChromeDriver();

		break;


		case "Firefox":  driver = new FirefoxDriver();

		break;


		case "Edge":  driver = new EdgeDriver();

		break;

		default:
			System.out.println("Invalid Browser");
			break;
		}

		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));


	}


	@DataProvider(name = "loginData")
	public Object[][] getLoginData() {

		return new Object[][] {

			{"dk3931055@gmail.com", "Dinesh@123"},
			{"dk@gmail.com", "Dinesh@123"},
			{"dk3931055@gmail.com", "Dinesh123"},
			{"dk3931055", "Dinesh#123"}
		};
	}



	@Test(dataProvider = "loginData")
	public void login (String user, String pass) {

		WebElement userName = driver.findElement(By.id("email"));
		userName.clear();
		userName.sendKeys(user);

		WebElement password = driver.findElement(By.id("pass"));
		password.clear();
		password.sendKeys(pass);


		WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));
		btnLogin.click();


		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}


		if (user.equals(correctUserName)&& pass.equals(correctPassword)) {

			String pageSource = driver.getPageSource();
			Assert.assertTrue(pageSource.contains("Login Successful") || pageSource.contains("Welcome"),"Possitive login failed for: " + user);
		}

		else {
			String pageText = driver.getPageSource();
			boolean isErrorShown = pageText.contains("Invalid") || pageText.contains("Incorrect") || pageText.contains("Login Failed") || driver.getCurrentUrl().contains("login");

			Assert.assertTrue(isErrorShown, "Negative login failed for: " + user);

		}





	}


	@AfterMethod
	public void afterClass() {
		if (driver != null) {

			driver.quit();

		}

	}

}