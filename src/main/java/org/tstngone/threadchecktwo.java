package org.tstngone;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class threadchecktwo {
	@Test
	private void TC4() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://toolsqa.com/");
		driver.manage().window().maximize();
		
		
	}
	@Test
	private void TC5() {
		WebDriverManager.chromedriver();
		WebDriver driver=new ChromeDriver();
		driver.get("https://candymapper.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	private void TC6() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
	}

}
