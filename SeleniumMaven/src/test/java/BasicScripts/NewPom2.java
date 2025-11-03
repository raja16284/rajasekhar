package BasicScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewPom2 {

	@FindBy(xpath="//h2[text()='New User Signup!']")
	private WebElement newuser;
	@FindBy(xpath="//input[@type='text']")
private WebElement name;
	@FindBy(xpath="(//input[@type='email'])[2]")
private WebElement email;
	@FindBy(xpath="//button[text()='Signup']")
private WebElement button;

	
	NewPom2(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
		
		public void newuser()
		{
newuser.isDisplayed();
		}
		
		public void name()
		{
name.sendKeys("rajasekhar");		

		}
		public void email()
		{
email.sendKeys("rajasekha5r5@gmail.com");		

		}
		public void submit() {
			
			button.click();
		}

		

}
