package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AppTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        driver.findElement(By.id("login-button")).click();

        WebElement userName = driver.findElement(By.name("user-name"));
        WebElement userPassword = driver.findElement(By.name("password"));

        driver.findElement(By.name("user-name")).sendKeys("user");
        Thread.sleep(3000);
        userName.clear();
        userName.sendKeys("standard_user");

        userPassword.sendKeys("secret_sauce");
        driver.findElement((By.className("submit-button"))).click();
    }
}
