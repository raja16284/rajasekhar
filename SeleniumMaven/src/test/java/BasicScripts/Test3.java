package BasicScripts;

import org.testng.annotations.Test;

public class Test3 {
	@Test(priority=0,invocationCount=4,enabled=false)
	public void begening() {
		System.out.println("execution started");
	}
	@Test(priority=1)

	public void signup() {
		System.out.println("signed up successfully");

	}
	@Test(priority=2)


	public void login() {
		System.out.println("logged in successfully");

	}
	@Test(priority=3)


	public void logout() {
		System.out.println("logged out successfully");

	}
	@Test(priority=4)


	public void ending() {
		System.out.println("execution completed successfully");

	}


}
