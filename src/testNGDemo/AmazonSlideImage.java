package testNGDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AmazonSlideImage{

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        // Set ChromeDriver path
     //   System.setProperty("webdriver.chrome.driver",
       //         "C:\\Drivers\\chromedriver.exe");

        // Launch Chrome browser
        driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Amazon website
        driver.get("https://www.amazon.com/");
    }

    @Test
    public void clickSlideImageTest() {

        // Locate slide image/card using ID
        WebElement slideImage =
                driver.findElement(
                        By.id("CardInstance5a0ZZTvyQQzX1hkx8-H58g"));

        // Click the slide image
        slideImage.click();

        // Print confirmation message
        System.out.println("Amazon slide image clicked successfully");
    }
/*
    @AfterMethod
    public void tearDown() {

        // Close browser
        driver.quit();
    }
    */
}
