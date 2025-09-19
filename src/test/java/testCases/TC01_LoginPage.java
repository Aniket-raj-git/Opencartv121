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

public class TC01_LoginPage extends BaseClass {

	@Test
	public void verifyLogin() throws InterruptedException
	{
		Login_page lp = new Login_page(driver);
		lp.enterusername(p.getProperty("email"));
		lp.enterpassword(p.getProperty("password"));
		lp.clickbtn();
		//String message = lp.verifytext();
		
		//sAssert.assertEquals(message,"Dashboard");
		
		
	
	}
		
	

	
	
	
			
		
		
	}

