package testNGDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
//import java.util.List;

public class FetchData {

    WebDriver driver;

    @Test
    public void productPage() throws Exception {

    	driver = new EdgeDriver();
    	
    	String  expUrl = "https://mail.rediff.com/cgi-bin/login.cgi";
    	
    	driver.get(expUrl);
    	String acctUrl = driver.getCurrentUrl();

    	Assert.assertEquals(acctUrl, expUrl);
    	
        // Maximize browser
        driver.manage().window().maximize();
        
        String expSignTitle = "Rediffmail - Free Email for Login with Secure Access";
        String acctSignTitle = driver.getTitle();
        System.out.println(acctSignTitle);
        Assert.assertEquals(acctSignTitle, expSignTitle);
        System.out.println(driver.findElement(By.className("signin-btn")).getLocation());
        
        System.out.println(driver.findElement(By.id("remember")).isSelected()); //True
        driver.findElement(By.id("remember")).click(); //unchecked
        System.out.println(driver.findElement(By.id("remember")).isSelected()); //false
        
        System.out.println(driver.findElement(By.className("signin-btn")).isEnabled());
        System.out.println(driver.findElement(By.className("signin-btn")).isDisplayed());

        
        Assert.assertEquals(driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).getText(),"Get a new Rediffmail ID" );
        
        driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).click();
        
       // Thread.sleep(2000); - it's not advisable
        
        Assert.assertEquals(driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).getAttribute("placeholder"), "Enter your full name");
        
        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByVisibleText("Bermuda");
        country.selectByVisibleText("India");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.alertIsPresent());

        //System.out.println(driver.getPageSource());
        
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
        
        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60)); // handles all time out issue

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
