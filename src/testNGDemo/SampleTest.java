package testNGDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;


public class SampleTest {
    @Test
    public void Login() {
    	WebDriver driver;
    	driver = new EdgeDriver(); // Initialize WebDriver
        driver.manage().window().maximize();
        driver.get("http://www.saucedemo.com");
        WebElement username = driver.findElement(By.id("user-name"));  
        username.sendKeys("standard_user");
        driver.findElement(By.name("password")).sendKeys("secret_sauce");
       // driver.findElement(By.id("login-button")).click();
        driver.findElement(By.className("submit-button")).click();
        driver.close();
    }
 }

