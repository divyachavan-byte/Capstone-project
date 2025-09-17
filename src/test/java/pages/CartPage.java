package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	 private WebDriver driver;

	    public CartPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
		}

@FindBy(xpath="//div[text()='Checkout']") private WebElement checkout;

@FindBy(xpath="(//div[@class='shelf-item__del'])[1]") private WebElement Remove;

@FindBy(xpath="(//span[@class='bag__quantity']") private WebElement bag;

public WebElement getCheckout() {
		return checkout;
	}

public WebElement getRemove() {
		return Remove;
	}

public WebElement getBag() {
		return bag;
	}
}
