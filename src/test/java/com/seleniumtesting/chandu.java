package com.seleniumtesting;

import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class chandu {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(5));
		driver.manage().window().maximize(); 
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		

driver.get("https://www.google.com");


		
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("protien oats");
		search.sendKeys(Keys.ENTER);
		
		
		String parentwindow = driver.getWindowHandle();
			
		
		driver.findElement(By.xpath("(//h2[contains(@class,'a-size-base-plus a-spacing-none')])[2]")).click();
		
		Set<String> windowhandles  = driver.getWindowHandles();
		for(String windowhandle : windowhandles)
		{
			if(!windowhandle.equals(parentwindow))
			{
				driver.switchTo().window(windowhandle);
				File srcfile = screenshot.getScreenshotAs(OutputType.FILE);
				File destfile = new File("./chanduss/chand.png");
				FileUtils.copyFile(srcfile, destfile); 
				
			}
		}
		
		
		
		
		 
		
		
		
	}

}
