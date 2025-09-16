package my_driver;

import org.openqa.selenium.WebDriver;

public class LoginDriverManager {
	// Thread safe WebDriver and store multiple drivers
	// ThreadLocal -> is a special java class that store mutilple methods of thred
	// ThreadLocal<WebDriver> -> means
	/* ThreadLocal uses same reference but works indivisually for each driver
	 * 1. Thread 1 -> ChromeDriver
	 * 2. Thread 2 -> FirefoxDriver
	 */
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public void setDriver(WebDriver driverReference) {
		driver.set(driverReference);
	}
	
	public WebDriver getDriver() {
		return driver.get();
	}
	
	public void removeDriver() {
		driver.get().quit();
		driver.remove();
	}
}