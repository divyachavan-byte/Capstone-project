package tests;

import org.openqa.selenium.By;

import org.testng.Assert;
import org.testng.annotations.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.configuration.Theme;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;
import utils.BaseTest;
import listeners.ExtentManager;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.WebElement;

public class ExecutionTest extends BaseTest {
	LoginPage loginPage;
    ProductPage productPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;

    ExtentReports report;
    com.aventstack.extentreports.reporter.ExtentSparkReporter htmlreport;
    WebDriverWait wait;
		
    @BeforeTest
    public void setupReport() {
        htmlreport = new com.aventstack.extentreports.reporter.ExtentSparkReporter("test-output/extent-reports/ExecutionReport.html");
        report = new ExtentReports();
        report.attachReporter(htmlreport);

        // Report configuration
        report.setSystemInfo("Machine name", "Dell");
        report.setSystemInfo("Tester name", "Divya");
        report.setSystemInfo("OS", "Windows 11");
        report.setSystemInfo("Browser", "Google Chrome");

        htmlreport.config().setDocumentTitle("BSTack Demo Report");
        htmlreport.config().setReportName("Execution Details");
        htmlreport.config().setTheme(Theme.STANDARD);
    }

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    // ----------------- LOGIN TESTS -----------------
    @Test(priority = 1)
    public void loginValid() {
    	loginPage.login("demouser", "testingisfun99");
    	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement username = wait.until(
    	    ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Select Username']"))
    	);
    	Assert.assertTrue(driver.findElement(By.className("username")).isDisplayed());
    	ExtentManager.logPass("Login successful");

     }
 
    @Test(priority = 2)
    public void TC_002_loginInvalid() {
        loginPage.login("wrongUser", "wrongPass");
        WebElement errorDiv = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("api-error"))
        );
        Assert.assertTrue(driver.findElement(By.className("api-error")).isDisplayed());
        ExtentManager.logFail("Login failed as expected");
    }

    @Test(priority = 3)
    public void TC_003_loginEmpty() {
        loginPage.login("", "");
        Assert.assertTrue(driver.findElement(By.className("api-error")).isDisplayed());
        ExtentManager.logFail("Login failed as expected with empty credentials");
    }

    // ----------------- CART TESTS -----------------
    @Test(priority = 4)
    public void TC_004_addSingleItem() {
        productPage.getIphone12().click();
        Assert.assertTrue(driver.findElement(By.xpath("//*[@id=\"1\"]")).isDisplayed());
        ExtentManager.logPass("Single item added to cart");
    }

    @Test(priority = 5)
    public void TC_005_addMultipleItems() {
        productPage.getIphone12().click();
        productPage.getIphone12Mini().click();
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='2']")).isDisplayed());
        ExtentManager.logPass("Multiple items added to cart");
    }

    @Test(priority = 6)
    public void TC_006_removeItem() {
    	cartPage.getRemove().click();
        Assert.assertTrue(driver.findElement(By.xpath("(//div[@class='shelf-item__del'])[1]")).isDisplayed());
        ExtentManager.logPass("Item removed from cart");
    }

    // ----------------- CHECKOUT TESTS -----------------
    @Test(priority = 7)
    public void TC_007_placeOrderValid() {
        cartPage.getCheckout().click();
        checkoutPage.checkout("Divya", "Test", "Address 123", "State Maharashtra", "87655");
        Assert.assertTrue(checkoutPage.isPurchaseSuccessful(), "Order was not successful!");
        ExtentManager.logPass("Order placed successfully");
    }

    @Test(priority = 8)
    public void TC_008_checkoutWithoutItems() {
        loginPage.login("demouser", "testingisfun99");
        cartPage.getBag().click();
        Assert.assertTrue(driver.findElement(By.xpath("//div[text()='Continue Shopping']")).isDisplayed());
        ExtentManager.logFail("Checkout failed as expected without items");
    }

    @AfterTest
    public void tearDownReport() {
        report.flush();
    }
}