package mini_project;

import org.openqa.selenium.WebDriver;

public class FormDriverManager {
	
	// Thread safe WebDriver and store multiple drivers
	public static ThreadLocal<WebDriver> driver = new ThreadLocal();
	
	public void setDriver(WebDriver driverReference) {
		driver.set(driverReference);
	}
	
	public WebDriver getDriver() {
		return driver.get();
	}
	
	public void removeDriver() {
		if(driver != null) {
			driver.remove();
			driver = null;
		}
	}
}