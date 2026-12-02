package POM_CommanCode;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import UtilClass.UtilClass;

public class LoginPage  extends UtilClass {

	WebDriver driver ;
	
	@FindBy (xpath ="//h2[text()='Browsing as guest']") private WebElement Browsing_as_guest_Text ;
	
	@FindBy (xpath ="//p[text()='Log in to order faster.']") private WebElement Log_in_to_order_faster_Text ;

		
	@FindBy (xpath  = "//button[text()='Log in']") private WebElement LoginIn ;
	
	@FindBy (xpath  = "//h2[@id='radix-_r_15_']") private WebElement Log_in_by_phone_Text  ;


	@FindBy (xpath = "//button[text()=\"See the menu\"]") private WebElement See_the_menu_Button;
	
	
	@FindBy (xpath = "//input[@placeholder='10-digit mobile number']") private WebElement EnterMobileNumber  ;
	
	
	@FindBy (xpath = "//button[@type='submit']") private WebElement Submit  ;

	@FindBy (xpath = "(//span[@aria-hidden='true'])[11]") private WebElement digit1  ;

	@FindBy (xpath = "(//span[@aria-hidden='true'])[12]") private WebElement digit2  ;
	
	@FindBy (xpath = "(//span[@aria-hidden='true'])[13]") private WebElement digit3  ;
	
	@FindBy (xpath = "(//span[@aria-hidden='true'])[14]") private WebElement digit4  ;
	
	@FindBy (xpath = "//div[@class=\"relative flex justify-center gap-3 min-[360px]:gap-3.5\"]") 
	private WebElement digit  ;
	

	
	
	
	public  LoginPage (WebDriver driver ) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
		this.driver = driver ;

	}
	
	
public void is_Browsing_as_guest_Text () {
		
		expliciteWait(driver, Browsing_as_guest_Text);
		Assert.assertTrue(Browsing_as_guest_Text.isDisplayed());
		
		String Act__Browsing_as_guest_Text = Browsing_as_guest_Text.getText().trim();
		
		System.out.println(Act__Browsing_as_guest_Text);
		
	}

	public void is_Log_in_to_order_faster_Text () {
		
		expliciteWait(driver, Log_in_to_order_faster_Text);
		Assert.assertTrue(Log_in_to_order_faster_Text.isDisplayed());
		
		String Act__Log_in_to_order_faster_Text = Log_in_to_order_faster_Text.getText().trim();
		
		System.out.println(Act__Log_in_to_order_faster_Text);
		
	}
	
	
	
	public void is_loginButtonClick() {
		
		expliciteWait(driver, LoginIn);
		
		if (LoginIn.isDisplayed()) {
			
			LoginIn.click();
			
		}
		else {
			
			System.out.println("User Already login");
		}
			 
		
		}
	
	public void Is_EnterMobileNumber () throws InterruptedException {
		
//		expliciteWait(driver, Log_in_by_phone_Text);
//		Assert.assertTrue(Log_in_by_phone_Text.isDisplayed());
//		
		// Enter 10 digit mobile number 
        expliciteWait(driver, EnterMobileNumber);
        Assert.assertTrue(EnterMobileNumber.isDisplayed());
        EnterMobileNumber.click();
        EnterMobileNumber.sendKeys("7768868513");
      //  EnterMobileNumber.sendKeys(Number);
        
        expliciteWait(driver, Submit);
        Assert.assertTrue(Submit.isDisplayed());
        
        Submit.click();
        
        Thread.sleep(2000);
        
	}
		
		public void is_EnterOTPnumber () throws InterruptedException {
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			Actions actions = new Actions(driver);

			//Digit-1
			WebElement element1 = expliciteWait(driver, digit1);
			Assert.assertTrue(element1.isDisplayed());
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", element1);
			// Click visible OTP box using Actions
			actions.moveToElement(element1).click().sendKeys("1").perform();
			Thread.sleep(2000);

			
			//Digit-2	
			WebElement element2 = expliciteWait(driver, digit2);
			Assert.assertTrue(element2.isDisplayed());
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", element2);
			// Click visible OTP box using Actions
			actions.moveToElement(element2).click().sendKeys("2").perform();
			Thread.sleep(2000);

			
			//Digit-3
			WebElement element3 = expliciteWait(driver, digit3);
			Assert.assertTrue(element3.isDisplayed());
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", element3);		
			// Click visible OTP box using Actions
			actions.moveToElement(element3).click().sendKeys("3").perform();
			Thread.sleep(2000);
			
			
			//Digit-4
			WebElement element4 = expliciteWait(driver, digit4);
			Assert.assertTrue(element4.isDisplayed());
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", element4);
			// Click visible OTP box using Actions
			actions.moveToElement(element4).click().sendKeys("4").perform();
			Thread.sleep(2000);
			
			    
		}	
}
