package testNGDemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario {

	@Test(priority=1)
	public void first_testcase () {
		
		//Step 1
		System.out.println("first_testcase");
		//Assert.assertEquals("Hello", "Hello World");
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("Hello", "Hello");
		
		//Step 2
		System.out.println("Step 2");
		sa.assertEquals("Hello", "Hello");

		//Step 3
		System.out.println("Step 3");
		sa.assertEquals("Step3"," got failed");
		sa.assertAll();

		
		
	}
	
	@Test(priority=2)
	public void second_testcase () {
		System.out.println("second_testcase");
	}
	
	@Test(priority=3)
	public void third_testcase () {
		System.out.println("third_testcase");
	}
	
	
}
