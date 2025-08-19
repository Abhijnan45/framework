package testcases;

import org.testng.annotations.Test;

import pageobjects.AccountRegistrationPage;
import pageobjects.HomePage;
import testBase.BaseClass;





public class Tc1AccountReg extends BaseClass {

	
 
	@Test
	public void AccountRegistrationinput()
	{
		
		logger.info("----- Started ------");
		try {
		HomePage hp =new HomePage(driver);
		hp.clickmyaccount();
		logger.info("click successfull on myaccount");
		hp.clickregister();
		logger.info("click successfull on register");
		AccountRegistrationPage ap = new AccountRegistrationPage(driver);
		logger.info("providing all the details");
		ap.inputfisrtname("john");
		ap.inputLasttname("cena");
		ap.inputEmail("adf@gmail.com");
		ap.inputtelephone(Random());
		String pwd1= Random1();
		ap.inputpwd(pwd1);
		ap.inputcfpwd(pwd1);
		ap.checkbox();
		ap.buttoncont();
		}
		catch(Exception e){
			logger.error("test failed");
			
		}
		logger.info("----- Completed ------");
		
	}
	
	
	

}
