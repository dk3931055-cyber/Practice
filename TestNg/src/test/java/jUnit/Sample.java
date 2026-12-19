package jUnit;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {

	static WebDriver driver;

	@BeforeClass
	public static void beforeClass() {

		driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}


	@AfterClass
	public static void afterClass() {

		driver.quit();

	}

	@Before
	public void beforeMethod()throws Exception {

		TakesScreenshot screenshot = (TakesScreenshot) driver;

		File s = screenshot.getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(s,new File("D:\\eclipse-workspace\\TestNg\\src\\test\\resources\\Output\\before.jpg"));

	}


	@After
	public void afterMethod()throws Exception {

		TakesScreenshot screenshot = (TakesScreenshot) driver;

		File s = screenshot.getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(s,new File("D:\\eclipse-workspace\\TestNg\\src\\test\\resources\\Output\\after.jpg"));

	}

	@Test
	public void login() throws InterruptedException {

		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("dk39310@gmail.com");
		String name = username.getDomProperty("value");

		if(name.equals("dk3931055@gmail.com")) {

			Assert.assertEquals("verify username","dk3931055@gmail.com", name);

			System.out.println("Username is correct" + name);
		}

		else {
			System.out.println("Username is wrong" + name);
		}

		WebElement password = driver.findElement(By.id("pass"));
		password.sendKeys("Dinesh123");

		String pass = password.getDomProperty("value");

		if(pass.equals("Dinesh@123")) {


			Assert.assertEquals("verify password", "Dinesh@123", pass);	

			System.out.println("password is correct" + pass);

		}

		else {
			System.out.println("Password is wrong " +pass);
		}


		WebElement btnlogin = driver.findElement(By.xpath("//button[@type='submit']"));
		btnlogin.click();

		Thread.sleep(3000);

		List<WebElement> errorList = driver.findElements(By.id("errorMessage"));
		if(errorList.size()>0) {
			String text = errorList.get(0).getText();

			System.out.println("Error message happened:" + text);
			Assert.assertTrue("Error message appeared", text.contains("Invalid Login details"));
		}

		else {

			System.out.println("No error message - Login successful");
			Assert.assertTrue("No error message - Login successful",true);
		}




	}




}
