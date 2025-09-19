package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import pageObjects.ADD_DEAL;
import pageObjects.Login_page;
import testBase.BaseClass;

public class Add_deal extends BaseClass{
	
	@Test 
	public void Add_deal_verify() throws InterruptedException {
		 Login_page lp = new Login_page(driver);
		 lp.enterusername(p.getProperty("email"));
		 lp.enterpassword(p.getProperty("password"));
		 lp.clickbtn();
		    
		    
        ADD_DEAL ad = new ADD_DEAL(driver);
        ad.quickadd();
        ad.AddDeal();
        ad.slt_dealtype();
        ad.open_dropdown();
        ad.select_stage();
        ad.slt_source();
        ad.enter_fname("Ashu");
        ad.enter_lname("Singh");
        ad.enter_phone("9876543210");
        ad.enter_email("aniket91@gmail.com");
        ad.click_submit();
        String borrowername =ad.text_name1();
        Assert.assertEquals(borrowername,"Ashu Singh");
        
        String stage_name =ad.getStage();
        Assert.assertEquals(stage_name,"New");
    }
		
		
		
		
		
		
		
		
		

}
