package org.tstngone;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Date;

import javax.swing.border.TitledBorder;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assrt extends Baseclss {
	private Object title;

//	@Test
//	private void tc1() throws InterruptedException {
//		launchUrl("https://en-gb.facebook.com/");
//		fbloginpojo f = new fbloginpojo();
//		Thread.sleep(3000);
//		passText("Selenium@gmail.com", f.getEmail());
//
//		passText("Inmakes", f.getPassword());
//
//	}

//@Test
//private void TC1() {
//	driver.get("https://en-gb.facebook.com/");
//	String pageTitle= pageTitle();
//	WebElement email = driver.findElement(By.id("email"));
//	email.sendKeys("selenium@inmakes.com");
//	//Hard assert
//	//Assert.assertTrue(title.Contains "facebook", "Check your page title");
//	Assert.assertTrue(pageTitle.contains("facebook"), "Check your page title");
//	
//	WebElement Passwd = driver.findElement(By.name("pass"));
//	Passwd.sendKeys("Password@123");
//
//}

	@Test
	private void TC2() {
		driver.get("https://en-gb.facebook.com/");
		String pageTitle = pageTitle();
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("selenium11@inmakes.com");
		// Soft Assert
		SoftAssert s = new SoftAssert();
		s.assertTrue(pageTitle.contains("facebook"), "Check your page Title");
		WebElement Passwd = driver.findElement(By.name("pass"));
		Passwd.sendKeys("Password@123");
	s.assertAll();

	}

	@BeforeMethod
	private void startdate() {

		Date d = new Date();
		System.out.println(d);

	}

	@AfterMethod
	private void enddate() {
		Date d = new Date();
		System.out.println(d);
	}

	@BeforeClass
	private void launchbrowser() {
		launchBrowser();
		windowMaximize();

	}

	@AfterClass
	private void closethebrowser() {
		System.out.println("close the browser");

	}

}
