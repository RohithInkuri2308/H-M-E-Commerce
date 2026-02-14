package HandM.testcases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import HandM.Base.Base;
import HandM.pageObjects.HomePageObjects;

public class MEN extends Base{
	public WebDriver driver;
	@BeforeMethod
	public void setUp() throws IOException {
		loadProperties();
		driver=intializeBrowser(prop.getProperty("browsername"));
		
	}
	@AfterMethod
	public void teardown() {
		driver.quit();
		driver.close();
	}
	@Test
	public void MenJeanClothing() {
		HomePageObjects homeObj=new HomePageObjects(driver);
		WebElement acceptBtn = driver.findElement(By.id("banner-accept-btn"));
        acceptBtn.click();
		homeObj.HoveronMen();
		homeObj.clickOnClothing();
		homeObj.clickOnJeans();
		String actual=homeObj.jeanstxt();
		String exp="MEN'S JEANS";
		System.out.println(actual);
		Assert.assertEquals(actual, exp);
		
	}
}
