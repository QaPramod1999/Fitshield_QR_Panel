package POM_DineInPetpooja;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import UtilClass.UtilClass;

public class OnlineOrder_Petpooja_URL extends UtilClass {

	WebDriver driver ;
	
	
	@FindBy (xpath = "//h1[@class='line-clamp-2 text-title text-on-hero']") private WebElement Welcome_to  ;
	
	@FindBy (xpath  = "//h1[@class=\"text-[32px] sm:text-[36px] font-extrabold text-[#1a1a1a] dark:text-white tracking-tight leading-tight\"]") private WebElement TableNoS ;

	@FindBy (xpath = "//p[text()='Welcome!']") private WebElement Welcome ;
	
	
	@FindBy (xpath = "//span[text()='Start Order']") private WebElement StartOrder ;
	



	public OnlineOrder_Petpooja_URL (WebDriver driver ) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
		this.driver = driver ;

	}
	
	
	
	public void is_OnlineOrder_PetPooja_QRURL() {
			
		driver.get("https://sandbox-app2.fitshield.tech/#/t/uKjrmg");
		}
	

		public void is_WelcomeTO_screen () {
			
			expliciteWait(driver, Welcome_to );
			Assert.assertTrue(Welcome_to.isDisplayed());
			
			String act = Welcome_to.getText().trim();
			System.out.println(act);

			//String Exp = "FITSHILED DINE IN RESTAUARANT";
			
			//Assert.assertEquals(act, Exp);
			
		}
		
		public void is_Table () {
			
			expliciteWait(driver, TableNoS);
			//Assert.assertTrue(TableNoS.isDisplayed());
			
			String Act = TableNoS.getText().trim();
			System.out.println(Act);
			String Exp = "Table A9";
			
		//	Assert.assertEquals(Act, Exp);
			
		}
		
		
		public void is_Welcome() {
			expliciteWait(driver, Welcome);
			//Assert.assertTrue(Welcome.isDisplayed());
			
			String Exp = "Welcome!";
			
			String Act = Welcome.getText().trim();
			System.out.println(Act);
			
		//	Assert.assertEquals(Act, Exp);
			
				
			
		}
		public void is_StartOrder() {
			
			javascriptExecutor(driver, StartOrder);
			StartOrder.click();
			
		}
	
}
