package com.selenium_script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistartionClick {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://javabykiran.in/other/CC/search");
	
	//check register message is display or not and message is displayed then it should be click register button.
	 WebElement clickRegister = driver.findElement(By.linkText("Register"));
	 boolean isDisplay = clickRegister.isDisplayed();
	 
	 if(isDisplay) {
		 System.out.println("Test Pass");
		 clickRegister.click();
	 }else {
		 System.out.println("Test Failed");
	 }
	 
}
}
