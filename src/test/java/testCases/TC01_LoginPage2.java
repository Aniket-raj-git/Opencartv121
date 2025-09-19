package testCases;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.ADD_DEAL;
import pageObjects.Login_page;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC01_LoginPage2 extends BaseClass {

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)
	public void verifyLogin(String email, String pwd) throws InterruptedException {
	    Login_page lp = new Login_page(driver);
	    lp.enterusername(email);
	    lp.enterpassword(pwd);
	    lp.clickbtn();

	    if(lp.isDashboardDisplayed()) {
	        lp.user_profile();
	        lp.click_logout();
	        Assert.assertTrue(true, "Login successful and Dashboard is displayed");
	    } else {
	        Assert.fail("Login failed - Dashboard not displayed");
	    }
	}
}
