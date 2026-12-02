package POM_DineInPetpooja;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import UtilClass.UtilClass;

public class Hungerlevel extends UtilClass {

	WebDriver driver ;
	
	@FindBy(xpath = "//span[@class=\"text-[17px] font-medium text-[#1a1a1a]/90\"]" ) private List <WebElement> Level ;
	
	@FindBy(xpath = "//span[@class=\"text-[17px] font-medium text-[#1a1a1a]/90\"]" ) private WebElement Level1 ;

	
//	@FindBy(xpath = "//span[text()='High']" ) private WebElement high ;
//	@FindBy(xpath = "//span[text()='High']" ) private WebElement high ;

	
	public Hungerlevel(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		PageFactory.initElements(driver, this);
		this.driver = driver ;

	}

	
	public void Hungerlevel_high () {
		
	expliciteWait(driver, Level1);
		
	for(int i = 0 ; i<Level.size() ; i++) {
		
		String Act = Level.get(i).getText().trim();
		
		//System.out.println(Act);
		String Ext = "High" ;
		
		if(Act.equalsIgnoreCase(Ext)) {
			Level.get(i).click();
		 System.out.println(Act);
        Assert.assertEquals(Act, Ext);

		}
		
	}
	
	}
}
						