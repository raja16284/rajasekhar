package BasicScripts;

import org.testng.annotations.Test;

public class HomePage1 {
	@Test(groups="smokeTestCases")
	public void checkTitle() {
		System.out.println(" Homepage Title displayed");
	}
	@Test(groups="sanityTestcases")

	public void checkUrl() {
		System.out.println(" Home pageUrl displayed ");

	}
	@Test(priority=2)


	public void checkElementVisibility() {
		System.out.println("Home page elements displayed  successfully");

	}
	

}
