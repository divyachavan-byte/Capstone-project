package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	 private WebDriver driver;
	
	public ProductPage(WebDriver driver) {
		this.driver = driver;

PageFactory.initElements(driver, this);
		}

@FindBy(xpath="(//div[text()='Add to cart'])[1]") private WebElement iPhone12;

@FindBy(xpath="(//div[text()='Add to cart'])[2]") private WebElement iPhone12Mini;

public WebElement getIphone12() {
		return iPhone12;
	}

public WebElement getIphone12Mini() {
    return iPhone12Mini;
	}
}
	
