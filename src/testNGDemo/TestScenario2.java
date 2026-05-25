package testNGDemo;

import org.testng.annotations.Test;

public class TestScenario2 {

	
	@Test(groups="Regression")
	public void first_testcase () {
		System.out.println("first_testcase");
	}
	
	@Test(groups="Smoke")
	public void second_testcase () {
		System.out.println("second_testcase");
	}
	
	@Test(groups={"Regression","Sanity"})
	public void third_testcase () {
		System.out.println("third_testcase");
	}
}
