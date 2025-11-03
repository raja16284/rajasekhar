package BasicScripts;

import java.util.Set;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Test2  extends GenericScript{
	@Test
	 void fbLogin() {
LoginPage lp=new LoginPage(driver);
lp.enterusn();
lp.enterpsw();
lp.clicklogin();
System.out.println("Execution completed");
Reporter.log("Testcase executed",true);
		 
	 }
	@Test
	public void getpt() {
String		pt=driver.getWindowHandle();
System.out.println(pt);
	
	}
	@Test
	public void getct() {
Set<String>		tabs=driver.getWindowHandles();
System.out.println(tabs);
	
	

	}
	
}
