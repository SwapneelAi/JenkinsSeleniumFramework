package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OldTest {
	
	@BeforeSuite
	public void beforeSuit() {
		System.out.println("[OldTest] -> beforeSuit");
	}
	
	@Test(groups= {"smoke"})
	public void test_1() {
		System.out.println("[OldTest] -> smoke_test_1");
	}
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("[OldTest] -> beforeTest");
	}
	
	@Test(groups= {"regression"})
	public void test_2() {
		System.out.println("[OldTest] -> regression_test_2");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("[OldTest] -> beforeClass");
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("[OldTest] -> beforeMethod");
	}
	
	@Test(groups= {"smoke", "regression"})
	public void test_3() {
		System.out.println("[OldTest] -> smoke_regression_test_3");
	}
	
	@AfterTest
	public void afterTest() {
		System.out.println("[OldTest] -> afterTest");
	}
	
	@AfterMethod
	public void afterMethod() {
		System.out.println("[OldTest] -> afterMethod");
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("[OldTest] -> afterClass");
	}
	
	@AfterSuite
	public void afterSuite() {
		System.out.println("[OldTest] -> afterSuite");
	}
	
	// --------- GROUP HOOKS -----------
	@AfterGroups("smoke")
	public void afterSmokeGroup() {
		System.out.println("afterSmokeGroup -> [OldTest]");
	}
	
	@BeforeGroups("smoke")
	public void beforeSmokeGroup() {
		System.out.println("beforeSmokeGroup -> [OldTest]");
	}
	
	@BeforeGroups("regression")
	public void beforeRegressionGroup() {
		System.out.println("beforeRegressionGroup -> [OldTest]");
	}
	
	@AfterGroups("regression")
	public void afterRegressionGroup() {
		System.out.println("afterRegressionGroup -> [OldTest]");
	}
	
	
	
	
}