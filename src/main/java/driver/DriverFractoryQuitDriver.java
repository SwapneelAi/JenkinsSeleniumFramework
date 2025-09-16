package driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFractoryQuitDriver {

	private static WebDriver driver;

	// Singleton pattern: only one driver instance
	public static WebDriver createDriver(String browser) {
		if (driver == null) {
			switch (browser.toLowerCase()) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
			case "edge":
				driver = new EdgeDriver();
				break;
			default:
				throw new IllegalArgumentException("Browser is not supported: " + browser);
			}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		return driver;
	}

	public static void quitDriver() {
		if (driver != null) { 		// 1️. Check: Is there an active WebDriver instance?
			driver.quit(); 			// 2️. Close all browser windows & end session
			driver = null; 			// 3️. Remove the driver reference from memory
		}
	}
}