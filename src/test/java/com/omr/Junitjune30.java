package com.omr;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Junitjune30 {
	
	static WebDriver driver;
	
    @AfterClass
    public static void afterclass() {
    	
    	driver.quit();
    	
    	
		

	}
    
    @BeforeClass
    public static void beforeclass() {
    	
    	driver = new ChromeDriver();
    	driver.get("https://www.facebook.com/");
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		

	}
    
   
	@Before
    public void beforemethod() throws IOException{
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("D:\\Screenshots\\screenshot\\before.png"));

	}
    
    @After
   public void aftermethod() throws IOException {
    	TakesScreenshot screenshot = (TakesScreenshot) driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("D:\\Screenshots\\screenshot\\after.png"));

}
    @Test
    
    public void login() {
    	WebElement txtemail = driver.findElement(By.xpath("//input[@name='email']"));
    	txtemail.sendKeys("santhoshkumarkocas@gmail.com");
    	
	
	WebElement txtpass = driver.findElement(By.xpath("//input[@name='pass']"));
    txtpass.sendKeys("Santhosh@1995");
    
    WebElement btnlogin = driver.findElement(By.xpath("//div[@role='none']"));
    btnlogin.click();
	
	

	}
    

	}
	 
	
	


