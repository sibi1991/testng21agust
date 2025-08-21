package org.tstngone;

import java.util.Date;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class challenge extends Baseclss {
	@Test(invocationCount = 3)
	private void tc1() throws InterruptedException {
		launchUrl("https://en-gb.facebook.com/");
		fbloginpojo f = new fbloginpojo();
		Thread.sleep(3000);		
		passText("Selenium@gmail.com", f.getEmail());
		
		passText("Inmakes", f.getPassword());

	}
	
	@Test(enabled=false)
	private void tc9() {
		launchUrl("https://www.amazon.in/");
		
	}
	
	@Test(enabled=false)
	private void tc10() {
		launchUrl("https://www.flipkart.com/");
		
	}
	@Test(enabled=false)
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
