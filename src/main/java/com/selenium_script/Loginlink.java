package com.selenium_script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginlink {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://javabykiran.in/other/CC/search");
	
	WebElement loginLink = driver.findElement(By.linkText("Login"));
	boolean isDisplay = loginLink.isDisplayed();
	
	if(isDisplay) {
		System.out.println("Test case Pass");
	}else {
		System.out.println("Test case failed");
	}
	
}
}
