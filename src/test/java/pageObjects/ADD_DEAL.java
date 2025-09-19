package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ADD_DEAL extends BasePage{
	
//Constructor	
	public ADD_DEAL(WebDriver driver)
	{
		super(driver);
	}


//WebElements or Locators
	
 @FindBy(xpath="//span[@class='ri-function-line font-24']")
 WebElement btn_quickadd;
 
 @FindBy(xpath="//div/h4[text()='Add Deal']")
 WebElement txt_addDeal;
 
 @FindBy(xpath="//select[@name='dealType']")
 WebElement select_deal;
 
 @FindBy(xpath="//div[@class='multiselect-wrapper']")
WebElement dropdownStage;

 @FindBy(xpath = "//li//span[contains(text(), 'New')]")
 WebElement optionNew;
 
 @FindBy(xpath="//select[@name='source']")
 WebElement select_source;
 
 @FindBy(xpath="//input[@placeholder='Enter first name']")
 WebElement txt_firstName;
 
 @FindBy(xpath="//input[@placeholder='Enter last name']")
 WebElement txt_lname;
 
 @FindBy(xpath="//input[@placeholder='Enter phone number']")
 WebElement txt_phone;
 
 @FindBy(xpath="//input[@placeholder='Enter email']")
 WebElement txt_Email;	
	
 @FindBy(xpath="//button[@type='submit']")
 WebElement btn_submit;
 
 @FindBy(xpath="//h6[.='Ashu Singh']")
 WebElement  text_name;
 
 @FindBy(xpath="//div[@class='stepper-container workflow-bar-scrollbar']//li//h5[text()='New']")
 WebElement stage_asNew;
	
// Action Methods
 
 public void quickadd()
 {
	 btn_quickadd.click();
 }
 
 public void AddDeal()
 {
	 txt_addDeal.click();
 }
 
 public void slt_dealtype()
 {
	 Select select = new Select(select_deal);
	 select.selectByVisibleText("Lead");
			 
 }
 
 public void open_dropdown() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(dropdownStage)).click();
	}

	public void select_stage() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(optionNew)).click();
	}

 
 public void slt_source()
 {
	 Select select = new Select(select_source);
	 select.selectByVisibleText("Self Generated");
			 
 }
 
 public void enter_fname(String fname)
 {
	 txt_firstName.sendKeys(fname);
 }
 
 
 public void enter_lname(String lname)
 {
	 txt_lname.sendKeys(lname);
 }
 
 public void enter_phone(String phone)
 {
	 txt_phone.sendKeys(phone);
 }
 
 public void enter_email(String Email)
 {
	 txt_Email.sendKeys(Email);
 }
 
 public void click_submit()
 {
	 btn_submit.click();
 }
 
 public String text_name1()
 {
	 try{
	 return (text_name.getText());
	 }
	 catch(Exception e)
	 {
		 return(e.getMessage());
	 }
 }

public String getStage()
{
	return (stage_asNew.getText());

}
	
	
	
}
