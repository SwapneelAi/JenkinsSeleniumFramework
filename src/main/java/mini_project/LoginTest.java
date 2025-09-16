package mini_project;

import org.openqa.selenium.By;

public class LoginTest extends BaseTest{
	
	public void testLogin() {
		manager.getDriver().get("https://the-internet.herokuapp.com/login");
		
		manager.getDriver().findElement(By.id("username")).sendKeys("tomsmith");
		manager.getDriver().findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		manager.getDriver().findElement(By.xpath("//button[@class='radius' and @type='submit']")).click();
	}

}
