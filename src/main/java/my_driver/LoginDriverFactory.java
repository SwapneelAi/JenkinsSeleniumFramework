package my_driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LoginDriverFactory {
	
	public static WebDriver driver;
	
	 // Factory method to create driver instance
	public static WebDriver createDriver(String browser) {
		if(driver == null) {
			switch(browser.toLowerCase()) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
				default:
					throw new IllegalArgumentException("Browser not found: " + driver);
			}
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		return driver;
	}
	public static void quitDriver() {
		if(driver == null) {
			driver.quit();			// quit driver
			driver = null;			// Remove reference
		}
	}
}