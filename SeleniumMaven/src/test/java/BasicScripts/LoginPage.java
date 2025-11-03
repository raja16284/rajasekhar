package BasicScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
@FindBy(id="email")
	private WebElement usn;
@FindBy(name="pass")
private WebElement psw;
	@FindBy(name="login")
	private WebElement loginbutton;
	
	
	
	LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
		
		public void enterusn()
		{
			usn.sendKeys("raju");
			
		}
		
		public void enterpsw()
		{
			psw.sendKeys("raju");
			
		}
		public void clicklogin()
		{
			loginbutton.click();
		}

		
		
	}



