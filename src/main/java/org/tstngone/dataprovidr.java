package org.tstngone;

import java.util.Date;

import javax.xml.crypto.Data;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class dataprovidr extends Baseclss {
	@Test
	private void tc1() throws InterruptedException {
		launchUrl("https://en-gb.facebook.com/");
		fbloginpojo f = new fbloginpojo();
		Thread.sleep(3000);
		passText("Selenium@gmail.com", f.getEmail());

		passText("Inmakes", f.getPassword());

	}

	@Test
	private void tc9() {
		launchUrl("https://www.amazon.in/");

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
	private void tc5() {
		launchUrl("https://www.redbus.in/");

	}

	@Test
	private void tc6() {
		launchUrl("https://www.irctc.co.in/");

	}

	
	@Test(dataProvider = "Simple data")
	private void tc16( String e,  String pas) {
		WebElement Email = driver.findElement(By.id("email"));
		Email.sendKeys(e);
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys(pas);
	}
	
	@DataProvider(name = "Simple data")
	private Object[][] Dates() {
		return new Object[][] { { "abc@inmakes.com", "123" }, { "qwe@inmakes.com", "789" },
				{ "poin@inmakes.com", "963" }, { "yub@inmakes.com", "852" }, { "tyu@inmakes.com", "215" }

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
