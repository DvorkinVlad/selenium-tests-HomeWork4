package Selleniun_start_projects.Selleniun_start_projects;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertEquals;
import java.util.concurrent.TimeUnit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.lang.System;
public class PasswordFieldTests {
	
	static WebDriver  browser;
	 
	 @Before
	  public void setup() {
		 
			  System.setProperty("webdriver.gecko.driver","C:\\Driver\\geckodriver.exe");
		      browser = new FirefoxDriver();
		  	  browser.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
			  String url="https://testpages.eviltester.com/apps/7-char-val/";
		      browser.get(url);
		
	  }
	 
	 @Test
	 public void ValidPassword_Exactly7Chars() {
	 browser.findElement(By.name("characters")).clear();
	 browser.findElement(By.name("characters")).sendKeys("Vlad12*"); // 7 and one of them *
	 browser.findElement(By.name("validate")).click();
	 String result = browser.findElement(By.name("validation_message")).getAttribute("value");
	 String expected = "Valid Value";
	 assertEquals(expected, result);
	 }
	 
	 
	 @Test
	 public void InvalidPassword_Length6() {
	     browser.findElement(By.name("characters")).clear();
	     browser.findElement(By.name("characters")).sendKeys("Ab12*Z"); // 6
	     browser.findElement(By.name("validate")).click();
	     String result = browser.findElement(By.name("validation_message")).getAttribute("value");
	     String expected = "Invalid Value";
	     assertEquals(expected, result);
	 }
	 
	 @Test
	 public void InvalidPassword_Length8() {
	     browser.findElement(By.name("characters")).clear();
	     browser.findElement(By.name("characters")).sendKeys("Ab12*Z1B"); // 8
	     browser.findElement(By.name("validate")).click();
	     String result = browser.findElement(By.name("validation_message")).getAttribute("value");
	     String expected = "Invalid Value";
	     assertEquals(expected, result);
	 }
	 
	 
	 @Test
	 public void InvalidPassword_IllegalChar() {
	     browser.findElement(By.name("characters")).clear();
	     browser.findElement(By.name("characters")).sendKeys("Ab12*5$"); // 7 and one of them is a illegal char
	     browser.findElement(By.name("validate")).click();
	     String result = browser.findElement(By.name("validation_message")).getAttribute("value");
	     String expected = "Invalid Value";
	     assertEquals(expected, result);
	 }


}