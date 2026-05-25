package testNGDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumWebForm {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

      //  WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }

    @Test
    public void openSeleniumForm() {

        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        driver.getTitle();
        
        // <input type="text" class="form-control" name="my-text" id="my-text-id" myprop="myvalue">
        // <button type="submit" class="btn btn-outline-primary mt-3">Submit</button>
        
        WebElement textbox = driver.findElement(By.id("my-text-id"));
      //  WebElement submitbtn = driver.findElement(By.cssSelector("button"));
        textbox.sendKeys("Selenium");
      //  submitbtn.click();
        
        //--------------------------------------------
        //<input type="password" class="form-control" name="my-password" autocomplete="off">
        WebElement password = driver.findElement(By.name("my-password"));
        password.sendKeys("test123");
        
       //----------------------------------------------
       //<textarea class="form-control" name="my-textarea" rows="3"></textarea>
        WebElement textarea = driver.findElement(By.name("my-textarea"));
        textarea.sendKeys("This is a textarea");
        //----------------------------------------------
        //<input class="form-control" type="text" name="my-disabled" placeholder="Disabled input" disabled="">
        WebElement disabledtext = driver.findElement(By.name("my-disabled"));
        disabledtext.sendKeys("field is disbaled cant overwright");
        
        WebElement disabledinputfield = driver.findElement(By.name("my-disabled"));
        String hintText = disabledinputfield.getAttribute("Disabled input");
        System.out.println("Placeholder is: " + hintText);
        //----------------------------------------------
        //<input class="form-control" type="text" name="my-readonly" value="Readonly input" readonly>
       

       
         
    
    }

    @AfterMethod
    public void tearDown() {

     //   driver.quit();
    }
}

