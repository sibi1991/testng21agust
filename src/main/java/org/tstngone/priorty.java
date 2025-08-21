package org.tstngone;

import org.testng.annotations.Test;

public class priorty {
	@Test(priority = 7)
	private void tc7() {
		System.out.println("Testcase7");

	}

	@Test(priority = -25)
	private void tc2() {
		System.out.println("Testcase2");

	}

	@Test(priority = 19)
	private void tc4() {
		System.out.println("Testcase4");

	}

	@Test(priority = 3)
	private void tc22() {
		System.out.println("Testcase22");

	}

	@Test(priority = -24)
	private void tc17() {
		System.out.println("Testcase17");

	}

	@Test(priority = -50)
	private void tc71() {
		System.out.println("Testcase71");

	}

	@Test(priority = 37)
	private void tc37() {
		System.out.println("Testcase37");

	}

	@Test(priority = 28)
	private void tc1() {
		System.out.println("Testcase1");

	}

	@Test(priority = 13)
	private void tc10() {
		System.out.println("Testcase10");

	}

	@Test(priority = 4)
	private void tc15() {
		System.out.println("Testcase15");

	}

}
