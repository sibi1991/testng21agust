package org.tstngone;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class amazn extends Baseclss {
	@Test
	private void tc1() throws InterruptedException {
		launchUrl("https://en-gb.facebook.com/");
		fbloginpojo f = new fbloginpojo();
		Thread.sleep(3000);
		passText("Selenium@gmail.com", f.getEmail());

		passText("Inmakes", f.getPassword());

	}

	@DataProvider(name = "Amazon Data")
	private Object[][] amazonProvider() {
		return new Object[][] { { "football" }, { "slippers" }, { "Apple" }, { "Notebook" }, { "Pencil" }, { "shoes" }

		};

	}

	@Test(dataProvider = "Amazon Data")
	public void tc5(String product) throws AWTException {
		launchUrl("https://www.amazon.in/");
		windowMaximize();
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys(product);

		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

	@Test(enabled = false)
	private void tc10() {
		launchUrl("https://www.flipkart.com/");

	}

	@Test(enabled = false)
	private void tc15() {
		launchUrl("https://demoqa.com/");

	}

	
	
	
	
	
	@Test(invocationCount = 2)
	private void red() {
		launchUrl("https://www.redbus.in/");

	}

	@Test(invocationCount = 2)
	private void tc6() {
		launchUrl("https://www.irctc.co.in/");

	}

	@Test(dataProvider = "Simple data")
	private void tc16(String e, String pas) {
		WebElement Email = driver.findElement(By.id("email"));
		Email.sendKeys(e);
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys(pas);
	}

	@DataProvider(name = "Simple Data")
	private Object[][] Datetes() {
		return new Object[][] { { "abc@gmail.com", "123" }, { "asd@gmail.com", "1234" }, { "bnm@gmail.com", "12345" },
				{ "fgh@gmail.com", "123456" }

		};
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
