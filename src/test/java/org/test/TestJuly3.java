package org.test;

import java.time.Duration;

import org.base.Baseclass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestJuly3 extends Baseclass {

    // ================== LOGIN ==================
    @Test(priority = 1,groups= {"reg"})
    public void loginPage() {

        driver.findElement(By.id("email"))
                .sendKeys("santhoshkumarkocas@gmail.com");

        driver.findElement(By.id("pass"))
                .sendKeys("Santhosh@1995");

        driver.findElement(By.xpath("//button[@value='login']"))
                .click();

        WebElement user = waitForVisibility(
                By.xpath("//a[@data-testid='username']"));

        Assert.assertTrue(user.isDisplayed(), "Login failed");
    }

    // ================== SEARCH ==================
    @Test(priority = 2,groups = {"smoke"})
    public void productSearch() {

        driver.findElement(By.id("search"))
                .sendKeys("nuts", Keys.ENTER);

        WebElement result = waitForVisibility(
                By.xpath("//h5[contains(text(),'Search Result')]"));

        Assert.assertTrue(result.isDisplayed(), "Search failed");
    }

    // ================== LISTING PAGE ==================
    @Test(priority = 3,groups= {"smoke"})
    public void productListingPage() {

        waitForClickability(By.xpath("(//a[text()='Add'])[1]")).click();

        driver.findElement(By.id("cart-24")).click();

        WebElement cart = waitForClickability(
                By.xpath("//a[contains(text(),'Go To Cart')]"));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", cart);
    }

    // ================== MY CART ==================
    @Test(priority = 4,groups= {"reg"})
    public void myCart() {

        waitForClickability(By.xpath("//div[@data-target='#addressModal']")).click();

        new Select(waitForVisibility(By.id("address_type")))
                .selectByVisibleText("Home");

        driver.findElement(By.name("first_name")).sendKeys("Santhosh");
        driver.findElement(By.name("last_name")).sendKeys("Kumar");
        driver.findElement(By.name("mobile")).sendKeys("8778044756");
        driver.findElement(By.name("apartment")).sendKeys("No 452");
        driver.findElement(By.name("address")).sendKeys("Kelambakkam");

        new Select(waitForVisibility(By.name("state")))
                .selectByVisibleText("Tamil Nadu");

        new Select(waitForVisibility(By.name("city")))
                .selectByVisibleText("Chennai");

        driver.findElement(By.name("zipcode")).sendKeys("603103");

        waitForClickability(By.xpath("(//button[text()='Save'])[3]")).click();

        new Select(waitForVisibility(By.id("payment_type")))
                .selectByVisibleText("Debit Card");

        waitForClickability(By.xpath("//label[text()=' Visa ']")).click();

        driver.findElement(By.name("card_no"))
                .sendKeys("5555555555552222");

        new Select(driver.findElement(By.id("month")))
                .selectByVisibleText("June");

        new Select(driver.findElement(By.id("year")))
                .selectByVisibleText("2026");

        driver.findElement(By.name("cvv"))
                .sendKeys("123");

        waitForClickability(By.id("placeOrder")).click();

        // ================== RELLOGIN (SAFE) ==================
        try {

            if (driver.findElement(By.id("email")).isDisplayed()) {

                driver.findElement(By.id("email"))
                        .sendKeys("santhoshkumarkocas@gmail.com");

                driver.findElement(By.id("pass"))
                        .sendKeys("Santhosh@1995");

                driver.findElement(By.xpath("//button[@value='login']"))
                        .click();

                WebDriverWait wait =
                        new WebDriverWait(driver, Duration.ofSeconds(20));

                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[@data-testid='username']")));
            }

        } catch (Exception e) {
            System.out.println("Already logged in after order placement");
        }
    }

    // ================== ORDER CONFIRMATION ==================
    @Test(priority = 5,groups= {"smoke"})
    public void orderConfirmationPage() {

        driver.findElement(By.xpath("//a[@data-testid='username']")).click();

        driver.findElement(By.xpath("//a[text()='My Account']")).click();

        driver.findElement(By.id("v-pills-orders-tab")).click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement orderNumber = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[@data-testid='order_no1']/span")));

        String orderId = orderNumber.getText();

        System.out.println("================================");
        System.out.println("ORDER SUCCESSFUL");
        System.out.println("Order ID: " + orderId);
        System.out.println("================================");

        Assert.assertFalse(orderId.isEmpty(), "Order ID not generated");
    }
}


