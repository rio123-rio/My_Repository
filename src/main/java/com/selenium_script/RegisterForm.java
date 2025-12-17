package com.selenium_script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterForm {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://javabykiran.in/other/CC/search");
	
	WebElement clickRegister = driver.findElement(By.linkText("Register"));
	clickRegister.click();
	
	WebElement title = driver.findElement(By.name("title"));
	title.sendKeys("Test");
	
	WebElement firstName = driver.findElement(By.id("first_name"));
	firstName.sendKeys("sai");
	
	WebElement lastName = driver.findElement(By.id("last_name"));
	lastName.sendKeys("bhosale");
	
	WebElement Email = driver.findElement(By.name("email"));
	Email.sendKeys("rio1234@gmail.com");
	
	WebElement phone = driver.findElement(By.name("phone"));
	phone.sendKeys("1234567890");
	
	WebElement password = driver.findElement(By.id("password"));
	password.sendKeys("sai12345");
	
	WebElement confmPassword = driver.findElement(By.id("passconf"));
	confmPassword.sendKeys("sai12345");
	
	WebElement checkBox = driver.findElement(By.name("terms_agree"));
	checkBox.click();
	
	WebElement Register = driver.findElement(By.xpath("//*[@id='register_submit']"));
	Register.click();
	
}
}
