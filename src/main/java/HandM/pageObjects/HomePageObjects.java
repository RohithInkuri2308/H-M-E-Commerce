package HandM.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePageObjects {
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	//Objects
	@FindBy(xpath="//a[@id='men']")
	private WebElement MEN;

	@FindBy(id="men-shop-by-product-/en_in/men/shop-by-product.html")
	private WebElement Clothing;
	
	@FindBy(id="men-shop-by-product-jeans-/en_in/men/shop-by-product/jeans.html")
	private WebElement Jeans;
	
	@FindBy(xpath="//h1[contains(text(),'Men's Jeans')]/parent::main[@id='main-content']")
	private WebElement jeansTxt;
	public HomePageObjects(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	//Actions
	public void HoveronMen() {
		
	    wait.until(ExpectedConditions.visibilityOf(MEN));
		
		Actions action=new Actions(driver);
		action.moveToElement(MEN).perform();
	}
	
	public void clickOnClothing() {
		wait.until(ExpectedConditions.elementToBeClickable(Clothing)).click();
		
	}
	public void clickOnJeans() {
		wait.until(ExpectedConditions.elementToBeClickable(Jeans)).click();
	}
	public String jeanstxt() {
		return jeansTxt.getText();
	}
}
