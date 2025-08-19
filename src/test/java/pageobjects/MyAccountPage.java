package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//h2[normalize-space()='My Account']")
	WebElement header;
	
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logout;
	
	@FindBy(xpath = "//a[normalize-space()='Continue']")
	WebElement continuebtn;
	
	public boolean ismyaccountpageexists()
	{
		try {
			return(header.isDisplayed());			
		} catch (Exception e) {
			// TODO: handle exception
		
		return false;
		}
	}
	
	public void clicklogout()
	{
        logout.click();
	}
	public void clickcontinue()
	{
		continuebtn.click();
	}
	


}
