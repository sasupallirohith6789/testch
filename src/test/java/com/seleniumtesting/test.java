package com.seleniumtesting;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
 
public class test { 

    public static void main(String[] args) throws Exception {

    	WebDriverManager.chromedriver().setup();
    	WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	
    	driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
    	String Parentwindowhandle = driver.getWindowHandle();
    	System.out.print("window parent: " + Parentwindowhandle + driver.getTitle());
    	
    	login test = new login(driver);
    	test.handlebuttonparent();
    	
    	Set<String> windowhandles = driver.getWindowHandles();
    	for(String windowhandle : windowhandles)
    	{ 
    		System.out.println("childwindow,parent: " + windowhandle +driver.getTitle());
    		
    		if(!windowhandle.equals(Parentwindowhandle))
    		{
    			driver.switchTo().window(windowhandle);
    			driver.manage().window().maximize();
    			test.childwindowfirst();
    			Thread.sleep(3000);
    			driver.close();
    		}
    	}
    	
    	driver.switchTo().window(Parentwindowhandle);
    	test.parentsectioninput("hello ra ela vunav");
       
    }
}