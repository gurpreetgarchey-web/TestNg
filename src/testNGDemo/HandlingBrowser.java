package testNGDemo;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//Interview Question: what's the difference between get() and navigate() methods
// get() method - you can pass the url
// navigate() method - you can back(), forward(), refresh()

public class HandlingBrowser {
	WebDriver driver;
	
	@Test
	public void LaunchBrowser() throws Exception {
    	driver = new EdgeDriver(); // Initialize WebDriver
    	driver.get("https://www.google.com");
    	Thread.sleep(2000);
    	driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        driver.manage().window().maximize();
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().forward();
        Thread.sleep(2000);
        driver.navigate().refresh();
        Thread.sleep(2000);
        driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
       // driver.close(); // only one window current
        driver.quit(); // close all the window (automated software)
	}
}
