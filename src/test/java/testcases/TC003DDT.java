package testcases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;
import testBase.BaseClass;
import utilityfiles.DataProviders;

public class TC003DDT extends BaseClass {
	@Test(dataProvider = "excelData", dataProviderClass = DataProviders.class)
	public void verify_loginDDT(String email, String pwd, String stat) {

		logger.info("---- tc003 started ----");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickmyaccount();
			hp.clicklogin();

			LoginPage lp = new LoginPage(driver);
			lp.setemail(email);
			lp.setpwd(pwd);
			lp.clkbtn();

			MyAccountPage mp = new MyAccountPage(driver);
			boolean target = mp.ismyaccountpageexists();

			if (stat.equalsIgnoreCase("Valid")) {
				if (target == true) {
					mp.clicklogout();
					mp.clickcontinue();
					Assert.assertTrue(true);

				} else {
					Assert.assertTrue(false);
				}
				if (stat.equalsIgnoreCase("invalid")) {
					if (target == true) {
						mp.clicklogout();
						mp.clickcontinue();
						Assert.assertTrue(false);
					} else {
						Assert.assertTrue(true);
					}

				}
			}
		} catch (Exception e) {
			Assert.fail();
		}
		logger.info("---- tc003 started ----");

	}
}
