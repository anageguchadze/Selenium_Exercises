package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class AppTest {
    WebDriver driver;

//    @Test
//    public void logInWithCorrectData() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/");
//
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        driver.findElement(By.id("login-button")).click();
//
//        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "URLs doesn't match.");
//        Assert.assertEquals(driver.findElement(By.className("title")).getText(), "Products", "Text doesn't match.");
//
//        driver.quit();
//    }

    @Test
    public void logInWithIncorrectData() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user1");
        driver.findElement(By.id("password")).sendKeys("secret_sauce1");
        driver.findElement(By.id("login-button")).click();

        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "Epic sadface: Username and password do not match any user in this service");
        Assert.assertEquals(driver.findElement(By.className("error-message-container")).getCssValue("background-color"), "rgba(226, 35, 26, 1)");

//    WebDriver driver;
//
//    @BeforeClass
//    public void beforeClass(){
//        System.out.println("I am Before Class");
////        driver = new ChromeDriver();
////        driver.manage().window().maximize();
//    }
//
//    @BeforeMethod
//    public void beforeMethod(){
//        System.out.println("I am Before Method");
//    }
//
//    @Test
//    public void testA(){
//        System.out.println("I am test A");
//    }
//
//    @Test
//    public void testB(){
//        System.out.println("I am test B");
//    }
//
//    @AfterMethod
//    public void afterMethod(){
//        System.out.println("I am After Method");
//    }
//    @AfterClass
//    public void afterClass(){
//        System.out.println("I am After Class");
//    }

//    @Test(groups = "Smoke")
//    public void testA(){
//        System.out.println("I am test A");
//    }
//
//    @Test(groups = "Smoke")
//    public void testB(){
//        System.out.println("I am test B");
//    }
//
//    @Test(groups = "Smoke")
//    public void testC(){
//        System.out.println("I am test C");
//    }
//
//    @Test(groups = "Regression")
//    public void testD(){
//        System.out.println("I am test D");
//    }
//
//    @Test(groups = "Regression")
//    public void testE(){
//        System.out.println("I am test E");
//    }
//
//    @Test(groups = "Regression")
//    public void testF(){
//        System.out.println("I am test F");
//    }
//
//    @Test(groups = {"Regression", "Smoke"})
//    public void testG(){
//        System.out.println("I am test G");
//    }


//    @Test
//    public void firstTest(){
//        System.out.println("I am first test");
//        Assert.assertEquals(10, 10);
//    }
//
//    @Test(dependsOnMethods = "firstTest")
//    public void secondTest(){
//        System.out.println("I am second test");
//    }
    }
}
