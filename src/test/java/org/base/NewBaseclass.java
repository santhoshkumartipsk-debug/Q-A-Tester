package org.base;

	import java.io.File;
	import java.io.IOException;
	import java.time.Duration;

	import org.apache.commons.io.FileUtils;
	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.*;
	import org.testng.annotations.*;

	public class NewBaseclass {

	    public WebDriver driver;
	    public WebDriverWait wait;

	    // ================== BROWSER SETUP ==================
	    @BeforeClass
	    public void browserLaunch() {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	        driver.get("https://www.omrbranch.com/");
	    }

	    // ================== WAIT METHODS ==================
	    public WebElement waitForVisibility(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    public WebElement waitForClickability(By locator) {
	        return wait.until(ExpectedConditions.elementToBeClickable(locator));
	    }

	    // ================== SCREENSHOT BEFORE ==================
	    @BeforeMethod
	    public void takeScreenBefore() throws IOException {

	        TakesScreenshot ts = (TakesScreenshot) driver;

	        File src = ts.getScreenshotAs(OutputType.FILE);

	        FileUtils.copyFile(src,
	                new File("D:\\Testng Screenshots\\Before_"
	                        + System.currentTimeMillis() + ".png"));
	    }

	    // ================== SCREENSHOT AFTER ==================
	    @AfterMethod
	    public void takeScreenAfter() throws IOException {

	        TakesScreenshot ts = (TakesScreenshot) driver;

	        File src = ts.getScreenshotAs(OutputType.FILE);

	        FileUtils.copyFile(src,
	                new File("D:\\Testng Screenshots\\After_"
	                        + System.currentTimeMillis() + ".png"));
	    }

	    // ================== CLOSE BROWSER ==================
	    @AfterClass
	    public void tearDown() {

	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}


