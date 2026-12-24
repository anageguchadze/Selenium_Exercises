package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AppTest {

    WebDriver driver;

    @BeforeMethod
    public void beforeMethod(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void openYoutube(){
        driver.get("https://www.youtube.com/");
    }

    @Test
    public void openGoogle(){
        driver.get("https://www.google.com/");
    }

    @AfterMethod
    public void afterMethod() throws InterruptedException {
        Thread.sleep(3000);
        driver.close();
    }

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
