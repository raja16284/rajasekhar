package BasicScripts;

import org.testng.annotations.Test;

public class Test4 extends NewGeneric{
@Test
public void login()
{
	NewPom np=new NewPom(driver);
	np.Homepage();
	np.click();
	
	NewPom2 np2=new NewPom2(driver);
np2.newuser();
np2.name();
np2.email();
np2.submit();
NewPom3 np3=new NewPom3(driver);
np3.enteraccout();
np3.password();
np3.days();
np3.months();
np3.year();
np3.check1();
np3.check2();
np3.fn();
np3.ln();
np3.address();
np3.country();
np3.state();
np3.city();
np3.zipcode();
np3.mobilenumber();
np3.create();
driver.quit();





	
	
	
	
	
	
	
	
	
}
}
