package POM_CommanCode;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import UtilClass.UtilClass;

public class ProfilePage  extends UtilClass {

	WebDriver driver ;
	
	
	@FindBy (xpath = "(//button[@type='button'])[2]") private WebElement ProfileIcone  ;
	
	@FindBy (xpath  = "//button[@aria-label=\"Back\"]") private WebElement Back_button ;
	
	@FindBy (xpath  = "//h2[@id='radix-_r_15_']") private WebElement Log_in_by_phone_Text  ;


	@FindBy (xpath = "//button[text()=\"See the menu\"]") private WebElement See_the_menu_Button;
	
	
	@FindBy (xpath = "//input[@placeholder='10-digit mobile number']") private WebElement EnterMobileNumber  ;
	
	
	@FindBy (xpath = "//button[@type='submit']") private WebElement Submit  ;

	@FindBy (xpath = "(//span[@class='flex size-[60px] items-center justify-center rounded-control min-[360px]:size-16 border-[1.5px] border-transparent bg-badge text-display'])[1]") 
	private WebElement digit1  ;

	@FindBy (xpath = "(//span[@class='flex size-[60px] items-center justify-center rounded-control min-[360px]:size-16 border-[1.5px] border-transparent bg-badge text-display'])[2]") 
	private WebElement digit2  ;
	
	@FindBy (xpath = "(//span[@class='flex size-[60px] items-center justify-center rounded-control min-[360px]:size-16 border-[1.5px] border-transparent bg-badge text-display'])[3]") 
	private WebElement digit3  ;
	
	@FindBy (xpath = "(//span[@class='flex size-[60px] items-center justify-center rounded-control min-[360px]:size-16 border-[1.5px] border-transparent bg-badge text-display'])[4]") 
	private WebElement digit4  ;
	
	@FindBy (css = "span[class=\"flex size-[60px] items-center justify-center rounded-control min-[360px]:size-16 border-[1.5px] border-transparent bg-badge text-display\"]") 
	private WebElement digit  ;
	


	public  ProfilePage (WebDriver driver ) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
		this.driver = driver ;

	}
	
	
	public void is_ProfileIcon () {
			 
		expliciteWait(driver, ProfileIcone);
		Assert.assertTrue(ProfileIcone.isDisplayed());
		
		ProfileIcone.click();
		
	
		}		
	
		
		 public void is_Back_button() {
			
			expliciteWait(driver, Back_button);
			Assert.assertTrue(Back_button.isDisplayed());
			Back_button.click();
				 
			
			}
	
	
		
		
}
