package BasicScripts;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test1 extends GenericScript
{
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
	public void fetchTitle() {
String		title=driver.getTitle();
System.out.println(title);
	
	}
	@Test
	public void fetchUrl() {
String		url=driver.getCurrentUrl();
System.out.println(url);
	
	
	}
	
	
}
