package testNGDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
//import java.util.List;

public class SauceDemoAutomation {

    WebDriver driver;

    @Test
    public void setup() {

    	driver = new EdgeDriver();
    	
    	String  expUrl = "https://www.saucedemo.com";
    	
    	driver.get(expUrl);
    	String acctUrl = driver.getCurrentUrl();

    	Assert.assertEquals(acctUrl, expUrl);
    	
        // Maximize browser
        driver.manage().window().maximize();

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open SauceDemo website
        driver.get("https://www.saucedemo.com/");
        
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");
        
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");
        
        WebElement clickbtn = driver.findElement(By.id("login-button"));
        clickbtn.click();
     /*   
        List<WebElement> items =
                driver.findElements(By.cssSelector("[class='inventory_item_name']"));

        // Print all item names
        for (WebElement item : items) {
            System.out.println(item.getText());
        }
    */    
   /*     
       List<WebElement> productlist_element = driver.findElements(By.cssSelector("[class='inventory_item_name']"));
       System.out.println(productlist_element.size());
        
        for (WebElement list: productlist_element) {
        	System.out.println(list.getText());
        }
   */
        
        WebElement menuButton =
                driver.findElement(By.id("react-burger-menu-btn"));
        menuButton.click();
    
        WebElement backpack =
                driver.findElement(By.linkText("Sauce Labs Backpack"));
        backpack.click();

        
/*
        // Login
        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();
                
 */               
    }
/*
    @Test
    public void clickMenuIconTest() {

        // Click top-left hamburger menu icon
        WebElement menuButton =
                driver.findElement(By.id("react-burger-menu-btn"));

        menuButton.click();
    
        WebElement backpack =
                driver.findElement(By.linkText("Sauce Labs Backpack"));

        backpack.click();

    }
*/

/*
    @AfterMethod
    public void tearDown() {

        // Close browser
        driver.quit();
    }
    */
}