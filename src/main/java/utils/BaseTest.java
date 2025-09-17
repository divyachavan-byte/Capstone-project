package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	  protected static WebDriver driver;

	  @BeforeMethod
	    public void setUp() {
		  driver = new ChromeDriver();   // Launch Chrome
	        driver.manage().window().maximize();
	        driver.get("https://bstackdemo.com/");
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}