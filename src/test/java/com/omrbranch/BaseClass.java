package com.omrbranch;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {
	
	
		
	
	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.omrbranch.com/");
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	        // Login
	        driver.findElement(By.id("email")).sendKeys("santhoshkumarkocas@gmail.com");
	        driver.findElement(By.id("password")).sendKeys("Santhosh@1995");
	        driver.findElement(By.xpath("//button[text()='Login']")).click();

	        WebElement txtWelcomeName = driver.findElement(By.xpath("//a[@data-testid='username']"));
	        System.out.println("Logged in as: " + txtWelcomeName.getText());

	        // Search product
	        WebElement txtSearch = driver.findElement(By.id("search"));
	        txtSearch.sendKeys("nuts" + Keys.ENTER);

	        WebElement txtSearchResult = driver.findElement(By.xpath("//h5[text()='Search Result - nuts']"));
	        System.out.println(txtSearchResult.getText());

	        driver.findElement(By.xpath("(//a[text()='Add'])[1]")).click();
	        driver.findElement(By.xpath("//button[@id='cart-24']")).click();

	        WebElement gotoCart = driver.findElement(By.xpath("//a[text()=' Go To Cart ']"));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click()", gotoCart);

	        // Address
	        driver.findElement(By.xpath("//div[@data-target='#addressModal']")).click();
	        Select select = new Select(driver.findElement(By.id("address_type")));
	        select.selectByVisibleText("Home");

	        driver.findElement(By.name("first_name")).sendKeys("Santhosh");
	        driver.findElement(By.name("last_name")).sendKeys("Kumar");
	        driver.findElement(By.name("mobile")).sendKeys("8778044756");
	        driver.findElement(By.name("apartment")).sendKeys("No 452");
	        driver.findElement(By.name("address")).sendKeys("Kelambakkam");

	        Select selectState = new Select(driver.findElement(By.name("state")));
	        selectState.selectByVisibleText("Tamil Nadu");

	        Select selectCity = new Select(driver.findElement(By.name("city")));
	        selectCity.selectByVisibleText("Chennai");

	        driver.findElement(By.name("zipcode")).sendKeys("603103");
	        driver.findElement(By.xpath("(//button[text()='Save'])[3]")).click();

	        // Payment
	        driver.navigate().refresh();
	        Select paymentType = new Select(driver.findElement(By.id("payment_type")));
	        paymentType.selectByVisibleText("Debit Card");

	        driver.findElement(By.xpath("//label[text()=' Visa ']")).click();
	        driver.findElement(By.name("card_no")).sendKeys("5555555555552222"); // dummy card
	        Select month = new Select(driver.findElement(By.id("month")));
	        month.selectByVisibleText("June");

	        Select year = new Select(driver.findElement(By.id("year")));
	        year.selectByVisibleText("2026");
	        driver.findElement(By.name("cvv")).sendKeys("123");

	        WebElement btnPlaceOrder = driver.findElement(By.id("placeOrder"));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btnPlaceOrder);
	        btnPlaceOrder.click();

	        // Wait for order confirmation
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        WebElement orderNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//a[class()=' nav-link font16 fontSemiBold text-capitalize active show']")));
	        System.out.println("Order ID: " + orderNumber.getText());

	
	

	}}



