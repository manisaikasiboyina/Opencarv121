package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
	
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	public void verify_loginDDT(String email,String pwd, String exp)
	{
		//logger.info("************Started TC003_LoginDDT**************** ");
	try {
	HomePage hp=new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	
	LoginPage lp=new LoginPage(driver);
	lp.setEmail(email);
	lp.setPassword(pwd);
	lp.clickLogin();
	
	MyAccountPage macc=new MyAccountPage(driver);
	boolean targetPage=macc.isMyAccountPageExists();
	
	if(exp.equalsIgnoreCase("Valid"))
	{
		if(targetPage==true)
		{
			Assert.assertTrue(true);
			macc.clickLogout();
		}
		else
		{
			Assert.assertTrue(false); 
		}
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==false)
			{
				Assert.assertTrue(false);
				macc.clickLogout();
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
	}
	}
	catch(Exception e)
	{
		Assert.fail();
	}
	//logger.info("************Finised TC003_LoginDDT**************** ");
	}
}
