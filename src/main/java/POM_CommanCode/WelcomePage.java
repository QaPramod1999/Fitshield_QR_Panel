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

public class WelcomePage  extends UtilClass {

	WebDriver driver ;
	

	@FindBy (xpath = "//h1[@class='line-clamp-2 text-title text-on-hero']") private WebElement Welcome_to  ;
	
	@FindBy (xpath  = "//span[@class='text-[13.5px] leading-[18px] font-bold text-ink group-data-[state=checked]:text-choice-selected-label']") private List <WebElement> hungry ;
	
	@FindBy (xpath  = "//span[@class='text-[13.5px] leading-[18px] font-bold text-ink group-data-[state=checked]:text-choice-selected-label']") private List <WebElement> Eatting  ;


	@FindBy (xpath = "//button[text()=\"See the menu\"]") private WebElement See_the_menu_Button;
	
	
	

	public  WelcomePage (WebDriver driver ) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
		this.driver = driver ;

	}
	
	
	public void is_WelcomeTO_screen () {
		
		expliciteWait(driver, Welcome_to );
		Assert.assertTrue(Welcome_to.isDisplayed());
		
		String act = Welcome_to.getText().trim();
		System.out.println(act);

		//String Exp = "FITSHILED DINE IN RESTAUARANT";
		
		//Assert.assertEquals(act, Exp);
		
	}
	
	public void is_hungry () {
		
		//expliciteWait(driver, hungry);
		//Assert.assertTrue(TableNoS.isDisplayed());
		
		String hungrytype1 = "Light bite" ;
		String hungrytype2 = "Regular" ;
		String hungrytype3 = "Regular" ;

		
		for(int i=0 ; i<hungry.size() ; i++) {
			
			String Act = hungry.get(i).getText().trim();
			
		//	System.out.println("hungry Type " + Act);
			
			if(hungrytype1.equalsIgnoreCase(Act)) {
				hungry.get(i).click();
			    System.out.println("hungry Type " + Act);

			}
		}
	
		
		
		
	}
	
	
	public void is_Eat_type () throws InterruptedException {
		
	
		String Eattype1 = "Light bite" ;
		String Eattype2 = "Balanced" ;
		String Eattype3 = "Indulgent" ;
		
		for(int i=0 ; i<Eatting.size() ; i++) {
			
			String Act = hungry.get(i).getText().trim();
			
		//	System.out.println("hungry Type " + Act);
			
			if(Eattype3.equalsIgnoreCase(Act)) {
				hungry.get(i).click();
			    System.out.println("Eat Type " + Act);

			}
			
			Thread.sleep(2000);
		}
		
	}
	
	public void is_See_the_menu_Button() {
		
		expliciteWait(driver, See_the_menu_Button);
		Assert.assertTrue(See_the_menu_Button.isDisplayed());
		See_the_menu_Button.click();
		
	}
	
	
}
