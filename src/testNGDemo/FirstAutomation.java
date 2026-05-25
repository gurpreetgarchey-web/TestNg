package testNGDemo;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class FirstAutomation {
	WebDriver driver;
	
	@BeforeMethod
	public void LaunchBrowser() {
    //	driver = new EdgeDriver(); // Initialize WebDriver
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
	}
	
	@AfterMethod
	public void CloseBrowser() throws Exception {
		Thread.sleep(5000);
	//	driver.close();
	}
	
	@Test(enabled=false)
    public void Login() throws Exception {
    	driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        WebElement username = driver.findElement(By.id("login1"));  
        username.sendKeys("it_santosh");
        driver.findElement(By.name("passwd")).sendKeys("12344");
        driver.findElement(By.className("signin-btn")).click();
    }
	
	@Test
	public void Registration() throws Exception {
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
       // driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID'] ")).click();
        driver.findElement(By.linkText("Get a new Rediffmail ID")).click();
        driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("John Seo");
        driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).clear();
        driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("David Leo");
        driver.findElement(By.cssSelector("[placeholder='Enter Rediffmail ID']")).sendKeys("gurpreetkaur");
        driver.findElement(By.cssSelector("[placeholder='Enter password']")).sendKeys("1234"); 
        
        WebElement dobday = driver.findElement(By.xpath("//select[@class='day']"));
        Select db = new Select(dobday);
        db.selectByIndex(4);
        
        WebElement dobmonth = driver.findElement(By.xpath("//select[@class='middle month']"));
        Select month = new Select(dobmonth);
        month.selectByIndex(2);
        
        WebElement dobyear = driver.findElement(By.xpath("//select[@class='year']"));
        Select year = new Select(dobyear);
        year.selectByIndex(42);
        
        
        driver.findElement(By.cssSelector("input[type='radio'][value='f']")).click();
        
        driver.findElement(By.xpath("//label[text()='I live in']")).click();
        
        Actions act = new Actions(driver);
        act.sendKeys(Keys.PAGE_DOWN).perform();

        
        driver.findElement(By.className("countryCodeText")).click();
        
        // Country
        
        
        /* This one works
        WebElement dropdownElement = driver.findElement(By.cssSelector("select#country"));
        // 2. Wrap it in a Select object
        Select dropdown = new Select(dropdownElement);
        dropdown.selectByValue("222"); 
        */
       /* This one works
        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByVisibleText("United States"); 
        
    */
        driver.findElement(By.cssSelector("[placeholder='Enter recovery email']")).sendKeys("gkaur.tech@gmail.com");
       
       /* 
        driver.findElement(By.cssSelector("input[type='checkbox'][name='chk_altemail2654f2be']")).click();
        
		WebElement checkbox = driver.findElement(By.cssSelector("input[type='checkbox']#altid_msg"));

		Example: Check if it's already selected
        if (!checkbox.isSelected()) {
        	checkbox.click();
		}
        
       driver.findElement(By.id("altid_msg")).click();
       driver.findElement(By.cssSelector("span #altid_msg"));
       */
        
        WebElement checkbox = driver.findElement(
        	    By.xpath("//label[contains(text(),'Click if you don't have an alternate ID')]/input"));
        if (!checkbox.isSelected()) {
        	checkbox.click();
        }
        
        driver.findElement(By.cssSelector("#mobno")).sendKeys("734-658-4764");    
       
       // driver.findElement(By.cssSelector("[placeholder='Enter Captcha']")).sendKeys("K77VV");     
        
	}
	

}
