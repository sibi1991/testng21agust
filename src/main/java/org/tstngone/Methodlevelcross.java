package org.tstngone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Methodlevelcross {
	@Test
	private void tc1() {
		System.out.println("TC3: " + Thread.currentThread().getId());
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();

	}

	@Test
	private void tc2() {
		System.out.println("TC2:" + Thread.currentThread().getId());
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();

	}

	@Test
	private void tc3() {
		WebDriverManager.chromedriver();
		WebDriver driver = new ChromeDriver();
		driver.get("https://en-gb.facebook.com/");
		WebElement Email = driver.findElement(By.id("email"));
		Email.sendKeys("inmakesinfotech1@gmail.com");
		WebElement Password = driver.findElement(By.name("pass"));
		Password.sendKeys("Password@12345");
	}

}
