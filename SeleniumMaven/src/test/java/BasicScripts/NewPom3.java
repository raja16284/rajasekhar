package BasicScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class NewPom3 {

	@FindBy(xpath="//b[text()='Enter Account Information']")
	private WebElement enteraccount;
	@FindBy(xpath="//input[@type='password']")
private WebElement password;
	@FindBy(xpath="//select[@id='days']")
private WebElement days;
	@FindBy(xpath="//select[@id='months']")
private WebElement months;
	@FindBy(xpath="//select[@id='years']")
private WebElement years;
	@FindBy(xpath="//input[@type='checkbox']")
private WebElement check1;
	@FindBy(xpath="//input[@type='checkbox' and @id='optin']")
private WebElement check2;
	@FindBy(xpath="//input[@id='first_name']")
private WebElement fn;
	@FindBy(xpath="//input[@id='last_name']")
private WebElement ln;
	@FindBy(xpath="//input[@id='address1']")
private WebElement address;
	@FindBy(xpath="//select[@id='country']")
private WebElement country;
	@FindBy(xpath="//input[@id='state']")
private WebElement state;
	@FindBy(xpath="//input[@id='city']")
private WebElement city;
	@FindBy(xpath="//input[@id='zipcode']")
private WebElement zipcode;
	@FindBy(xpath="//input[@id='mobile_number']")
private WebElement mobilenumber;
	@FindBy(xpath="//button[text()='Create Account']")
private WebElement create;




	
	NewPom3(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
		
		public void enteraccout()
		{
enteraccount.isDisplayed();
		}
		
		public void password()
		{
password.sendKeys("rajasekhar");		

		}
		public void days()
		{
Select s=new Select(days);
s.selectByIndex(1);
		}
		public void months() {
			Select s=new Select(months);
			s.selectByIndex(1);
		}
		public void year() {
			
			Select s=new Select(years);
				s.selectByIndex(1);

		}
		
		public void check1() {
			
check1.click();
		}
		
		public void check2() {
			
			check2.click();
					}
		public void fn() {
			
			fn.sendKeys("raju");
					}

		public void ln() {
			
			ln.sendKeys("raju");
					}
		public void address() {
			
			address.sendKeys("thimmaih badavane t dasarahalli vidyanagar 560057");
					}
		public void country() {
			Select s=new Select(country);

			s.selectByIndex(0);
					}
		public void state() {
			
			state.sendKeys("karnataka");
					}
		public void city() {
			
			city.sendKeys("bangalore");
					}
		public void zipcode() {
			
			zipcode.sendKeys("560057");
					}
		
		public void mobilenumber() {
			
			mobilenumber.sendKeys("8897585159");
					}
		
		public void create() {
			
			create.click();
			}

}
