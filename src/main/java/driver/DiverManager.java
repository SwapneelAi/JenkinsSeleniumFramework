package driver;

import org.openqa.selenium.WebDriver;

public class DiverManager {
	/* We have to create --> Shared WebDriver instance
	 * ThreadLocal<T> --> stores a separate copy of a variable for each thread.
	 * you store the driver in a ThreadLocal<WebDriver> variable. 
	 * This means:
	 * Thread 1 → has its own ChromeDriver.
	 * Thread 2 → has its own FirefoxDriver.
	 * They both live in the same variable name driver, but each is completely independent.
	 */
	
	// you are not only declaring the variable, you are also creating the ThreadLocal storage object immediately
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public void setDriver(WebDriver driverReference) {
		driver.set(driverReference);
	}
	
	public static WebDriver getDriver() {
		return driver.get();
	}
	
	public void removeDriver() {
		driver.get().quit();
		driver.remove();
	}
}
