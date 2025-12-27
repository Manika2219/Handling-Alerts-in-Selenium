package com.HandlingAlert;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class JavaScriptAlerts {

	@Test
	public void Alerts() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\SeleniumCompleteProgram\\HandlingAlertsIn Selenium\\Chrome Browser Jars\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		
		 driver.manage().window().maximize(); Thread.sleep(5000);
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Alert')]")).click();
		Alert alert = driver.switchTo().alert();
		Thread.sleep(2000); // (Optional) small pause; 800ms is plenty
		alert.accept();
		String result = driver.findElement(By.id("result")).getText();
		System.out.println(result);
		Assert.assertEquals(result, "You successfully clicked an alert");
		
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Confirm')]")).click();
		Alert alert1 = driver.switchTo().alert();
		Thread.sleep(2000);
		alert1.dismiss();
		String result2 = driver.findElement(By.id("result")).getText();
		System.out.println(result2);
		Assert.assertEquals(result2, "You clicked: Cancel");
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Confirm')]")).click();
		
		
		Alert alert3 = driver.switchTo().alert();
		Thread.sleep(2000);
		alert3.accept();
		String result3 = driver.findElement(By.id("result")).getText();
		System.out.println(result3);
		Assert.assertEquals(result3, "You clicked: Ok");
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Prompt')]")).click();
		
		
		driver.switchTo().alert().sendKeys("Hello Manika");
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		String result4 = driver.findElement(By.id("result")).getText();
		System.out.println(result4);
		Assert.assertEquals(result4, "You entered: Hello Manika");
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		
		String result5 = driver
				.findElement(By.xpath("//p[contains(text(),'Congratulations! You must have the proper credentials.')]"))
				.getText();
		Thread.sleep(2000);
		System.out.println(result5);
		Assert.assertEquals(result5, "Congratulations! You must have the proper credentials.");
		
		
		driver.quit();

	}
}
