package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

 // Sign In button
    
    @FindBy(xpath="//*[@id=\"signin\"]") private WebElement signIn;



    @FindBy(xpath="//div[text()='Select Username']") private WebElement username;

    @FindBy(xpath="//div[text()='Select Password']") private WebElement Password;
    @FindBy(xpath="//button[text()='Log In']") private WebElement Login;


    public WebElement getSignIn() {
    		return signIn;
    	}

    public WebElement getUsername() {
    		return username;
    	}

    	public WebElement getPassword() {
    		return Password;
    	}

    	public WebElement getLogin() {
    		return Login;
    	}


    public void login(String UN,String Pass)
    	{
    		getSignIn().click();
    		getUsername().sendKeys(UN);
    		getPassword().sendKeys(Pass);
    		getLogin().click();

    	}

}