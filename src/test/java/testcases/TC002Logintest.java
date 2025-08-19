package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;
import testBase.BaseClass;

public class TC002Logintest extends BaseClass {
	
	@Test(groups = "Sanity")
	public void verifylogin()
	{
		logger.info("--- Started ----");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickmyaccount();
		hp.clicklogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setemail(p.getProperty("email"));
		lp.setpwd(p.getProperty("password"));
		lp.clkbtn();
		
		MyAccountPage mp =new MyAccountPage(driver);
		boolean target = mp.ismyaccountpageexists();
		Assert.assertTrue(target);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("---- end -----");
	}

}
