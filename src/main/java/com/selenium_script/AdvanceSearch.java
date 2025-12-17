package com.selenium_script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdvanceSearch {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://javabykiran.in/other/CC/search");
	
	WebElement advanceSearch = driver.findElement(By.partialLinkText("Advanced Search"));
	boolean isEnable = advanceSearch.isEnabled();
	
	if(isEnable) {
		System.out.println("Advance Click is enable for click");
		advanceSearch.click();
	}else {
		System.out.println("Advance Click is not enable for click");
	}
}
}
