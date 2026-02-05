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
public class CalculatorTests {
	
	static WebDriver  browser;
	 
	 @Before
	  public void setup() {
		 
			  System.setProperty("webdriver.gecko.driver","C:\\Driver\\geckodriver.exe");
		      browser = new FirefoxDriver();
		  	  browser.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
			  String url="https://testpages.eviltester.com/styled/apps/calculator.html";
		      browser.get(url);
		
	  }
	 
	 @Test
		public void PositivePlusFunctionTest() {
	    	
			
				browser.findElement(By.id("button02")).click();
				browser.findElement(By.id("buttonplus")).click();
				browser.findElement(By.id("button03")).click();
				try {
					  Thread.sleep(1000);
					} catch (InterruptedException e) {
					  Thread.currentThread().interrupt();
					}
				
				browser.findElement(By.id("buttonequals")).click();
				System.out.println("hello");
				
				String result= browser.findElement(By.id("calculated-display")).getAttribute("value").toString();
				System.out.println(result);	
				String Expected= "5";
				assertEquals(Expected,result);
				
				
	 			}
	 
	 
	 
	 
	 
	 
	 @Test
		public void NegativePlusFunctionTest() {
	    	
			
				browser.findElement(By.id("button01")).click();
				browser.findElement(By.id("buttonplus")).click();
				browser.findElement(By.id("button02")).click();
				try {
					  Thread.sleep(1000);
					} catch (InterruptedException e) {
					  Thread.currentThread().interrupt();
					}
				
				browser.findElement(By.id("buttonequals")).click();
				System.out.println("hello");
				
				String result= browser.findElement(By.id("calculated-display")).getAttribute("value").toString();
				System.out.println(result);	
				String NotExpected= "4";
				assertNotEquals(NotExpected,result);
				
				
	 			}
	 
	 
	 @Test
		public void PositiveMinusFunctionTest() {
	    	
			
				browser.findElement(By.id("button03")).click();
				browser.findElement(By.id("buttonminus")).click();
				browser.findElement(By.id("button02")).click();
				try {
					  Thread.sleep(1000);
					} catch (InterruptedException e) {
					  Thread.currentThread().interrupt();
					}
				
				browser.findElement(By.id("buttonequals")).click();
				System.out.println("hello");
				
				String result= browser.findElement(By.id("calculated-display")).getAttribute("value").toString();
				System.out.println(result);	
				String Expected= "1";
				assertEquals(Expected,result);
				
				
	 			}
	 
	 
	 @Test
		public void NegativeMinusFunctionTest() {
	    	
			
				browser.findElement(By.id("button03")).click();
				browser.findElement(By.id("buttonminus")).click();
				browser.findElement(By.id("button02")).click();
				try {
					  Thread.sleep(1000);
					} catch (InterruptedException e) {
					  Thread.currentThread().interrupt();
					}
				
				browser.findElement(By.id("buttonequals")).click();
				System.out.println("hello");
				
				String result= browser.findElement(By.id("calculated-display")).getAttribute("value").toString();
				System.out.println(result);	
				String NotExpected= "2";
				assertNotEquals(NotExpected,result);
				
				
	 			}
	 
	 
	 @Test
		public void PositiveMultiplyFunctionTest() {
	    	
			
				browser.findElement(By.id("button02")).click();
				browser.findElement(By.id("buttonmultiply")).click();
				browser.findElement(By.id("button04")).click();
				try {
					  Thread.sleep(1000);
					} catch (InterruptedException e) {
					  Thread.currentThread().interrupt();
					}
				
				browser.findElement(By.id("buttonequals")).click();
				System.out.println("hello");
				
				String result= browser.findElement(By.id("calculated-display")).getAttribute("value").toString();
				System.out.println(result);	
				String Expected= "8";
				assertEquals(Expected,result);
				
				
	 			}
	 
	 
	 @Test
		public void NegativeMultiplyFunctionTest() {
	    	
			
				browser.findElement(By.id("button03")).click();
				browser.findElement(By.id("buttonmultiply")).click();
				browser.findElement(By.id("button04")).click();
				try {
					  Thread.sleep(1000);
					} catch (InterruptedException e) {
					  Thread.currentThread().interrupt();
					}
				
				browser.findElement(By.id("buttonequals")).click();
				System.out.println("hello");
				
				String result= browser.findElement(By.id("calculated-display")).getAttribute("value").toString();
				System.out.println(result);	
				String NotExpected= "8";
				assertNotEquals(NotExpected,result);
				
				
	 			}
	 


}