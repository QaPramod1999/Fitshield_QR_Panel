package POM_DineInPetpooja;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import UtilClass.UtilClass;

public class DinetableQR_URL extends UtilClass {

	WebDriver driver ;
	
	
	@FindBy (xpath = "//h1[@class=\"text-[28px]/9 font-extrabold break-words\"]") private WebElement fitshiled_dine_in_restauarant_name  ;
	
	@FindBy (xpath  = "//p[@class=\"text-[32px]/10 font-extrabold break-all\"]") private WebElement TableNoS ;

	@FindBy (xpath = "//p[text()='Welcome!']") private WebElement Welcome ;
	
	
	@FindBy (xpath = "//button[@type=\"button\"]") private WebElement StartOrder ;
	



	public DinetableQR_URL (WebDriver driver ) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
		this.driver = driver ;

	}
	
	
	public void is_QR_dine_URL() {
			
			driver.get("https://sandbox-app2.fitshield.tech/#/t/RAnETC");
		
		}
	

		public void is_fitshiled_dine_in_restauarant_name () {
			
			expliciteWait(driver, fitshiled_dine_in_restauarant_name );
			Assert.assertTrue(fitshiled_dine_in_restauarant_name.isDisplayed());
			
			String act = fitshiled_dine_in_restauarant_name.getText().trim();
			
			System.out.println(act);

			String Exp = "FITSHILED DINE IN RESTAUARANT";
			
			//Assert.assertEquals(act, Exp);
			
		}
		
		public void is_TableNumber  () {
			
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
