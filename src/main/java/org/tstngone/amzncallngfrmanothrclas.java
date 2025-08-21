package org.tstngone;

import org.testng.annotations.Test;

public class amzncallngfrmanothrclas {
	@Test (dataProvider="Amazon data", dataProviderClass = amazonbasclss.class)
	private void tc21(String data) {
		System.out.println(data);

	}

	@Test
	private void tc22() {

		System.out.println("Testcase 22");
	}

	@Test
	private void tc23() {
		System.out.println("Testcase 23");

	}
	
}
