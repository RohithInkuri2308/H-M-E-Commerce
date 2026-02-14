package HandM.Base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Base {
	WebDriver driver;
	public Properties prop;

	public void loadProperties() throws IOException {
		prop=new Properties();
		File file=new File(System.getProperty("user.dir")+"\\src\\main\\java\\HandM\\config\\config.properties");
		FileInputStream fis=new FileInputStream(file);
		prop.load(fis);
	}

	public WebDriver intializeBrowser(String browsername) {
		if(browsername.equalsIgnoreCase("chrome")) {
			driver =new ChromeDriver(); 
		}
		else if(browsername.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver(); 
		}
		else {
			driver=new FirefoxDriver();
		}
		driver.get(prop.getProperty("URL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		return driver;
	}
}
