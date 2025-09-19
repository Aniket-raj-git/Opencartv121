package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_page extends BasePage {


	public Login_page(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@name='email']")
	WebElement txtusername;

	@FindBy(xpath = "//input[@name='password']")
	WebElement txtpassword;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement btnContinue;

	@FindBy(xpath = "//h4[text()='Dashboard']")
	WebElement verifytext;
	
	@FindBy(xpath="//div[@class='global trigger']//div[@class='profile-icon-box']")
	WebElement profile;
	
	
	@FindBy(xpath="//p[text()='Logout']")
	WebElement logout;

	public void enterusername(String username) {
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].value='';", txtusername);
		    txtusername.sendKeys(username);
	}

	public void enterpassword(String password) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].value='';", txtpassword);
	    txtpassword.sendKeys(password);
	}

	public void clickbtn() {
		btnContinue.click();
	}

	public boolean isDashboardDisplayed() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        return wait.until(ExpectedConditions.textToBePresentInElement(verifytext, "Dashboard"));
	    } catch (Exception e) {
	        return false;
	    }
	}

	
	public void user_profile() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(profile)).click();
	}

	public void click_logout() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
