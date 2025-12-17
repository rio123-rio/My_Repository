package com.selenium_script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenInsta {
public static void main(String[] args) {
	//open chrome browser
	WebDriver driver = new ChromeDriver();
	//open URL
	driver.get("https://www.instagram.com/");
	driver.manage().window().maximize();
	
	//Enter valid username in username field
	WebElement username = driver.findElement(By.xpath("//*[@id='loginForm']/div[1]/div[1]/div/label/input"));
	username.sendKeys("saib@1284");
	
	//Enter Valid Password in password field
	WebElement password = driver.findElement(By.name("password"));
	password.sendKeys("sai1234");
	
	//Click On Login Button
	WebElement loginButton = driver.findElement(By.xpath("//*[@id='loginForm']/div[1]/div[3]"));
	loginButton.click();
	
	String actualResult = driver.getTitle();
	
	String expectedResult = "Welcome to Instagram";
	
	if(actualResult.equals(expectedResult))
	{
		System.out.println("test case pass");
	}else 
	{
		System.out.println("Test case Failed");
	}
}
}
