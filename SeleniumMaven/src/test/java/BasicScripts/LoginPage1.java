package BasicScripts;

import org.testng.annotations.Test;

public class LoginPage1 {
	@Test(groups="smokeTestCases")
	public void checkTitle() {
		System.out.println("Loginpage Title displayed");
	}

	@Test(groups="sanityTestcases")

	public void checkUrl() {
		System.out.println(" login pageUrl displayed ");

	}
	@Test(priority=2)


	public void checkElementVisibility() {
		System.out.println("login page elements displayed  successfully");

	}


}
