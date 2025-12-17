package com.selenium_script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchTextBox {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://javabykiran.in/other/CC/search");
	
	WebElement txtSearch = driver.findElement(By.className("search_input nomarg"));
	boolean isEnable = txtSearch.isEnabled();
	
	if(isEnable) {
		System.out.println("Test Case pass");
	}else
	{
		System.out.println("Test Case Failed");
	}
}
}
