package testNGDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AutomationExercises {

    WebDriver driver;

    @BeforeMethod
    public void openBrowser() {

        driver = new ChromeDriver();
        driver.get("https://automationexercise.com");

        driver.manage().window().maximize();
    }

    @Test
    public void testCases() {

    	// Click on 'Signup / Login' button
    	
    	WebElement icon = driver.findElement(By.className("fa-lock"));
    	icon.click();
    	
    	// Enter Name & Email Address
    	WebElement name = driver.findElement(By.cssSelector("[data-qa='signup-name']"));
    	name.sendKeys("Gurpreet Kaur");
    	
    	WebElement email = driver.findElement(By.cssSelector("[data-qa='signup-email']"));
    	email.sendKeys("gkaur.tech@gmail.com");
    	
    	//Click Signup button
    	WebElement signupbtn = driver.findElement(By.cssSelector("[data-qa='signup-button']"));
    	signupbtn.click();

    			
    }

    @AfterMethod
    public void closeBrowser() {

     //   driver.quit();
    }
}

