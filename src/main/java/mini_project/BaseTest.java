package mini_project;

public class BaseTest {
	protected FormDriverManager manager = new FormDriverManager();
	
	public void setUp() {
		manager.setDriver(FormDriverFactory.createDriver("chrome"));
	}
	
	public void tearDown() {
		manager.getDriver().quit();
		manager.removeDriver();
	}
}