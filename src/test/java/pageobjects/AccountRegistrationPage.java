package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {

		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtFirstName;

	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLastName;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEmail;

	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement txtTelephone;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtpwd;

	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txtcfpwd;
	@FindBy(xpath = "//input[@name='agree']")
	WebElement ckbox;
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement btn;

	public void inputfisrtname(String fname) {
		txtFirstName.sendKeys(fname);
	}

	public void inputLasttname(String Lname) {
		txtLastName.sendKeys(Lname);
	}

	public void inputtelephone(String tele) {
		txtTelephone.sendKeys(tele);
	}
	public void inputEmail(String email) {
		txtEmail.sendKeys(email);
	}

	public void inputpwd(String pwd) {
		txtpwd.sendKeys(pwd);
	}
	public void inputcfpwd(String pwd) {
		txtcfpwd.sendKeys(pwd);
	}

	public void checkbox() {
		ckbox.click();
	}

	public void buttoncont() {
		btn.click();
	}

}
