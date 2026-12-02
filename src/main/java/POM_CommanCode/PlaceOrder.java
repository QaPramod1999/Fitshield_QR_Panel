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

public class PlaceOrder  extends UtilClass {

	WebDriver driver ;
	
	
	@FindBy (xpath = "//h1[@class='line-clamp-2 text-title text-on-hero']") private WebElement Welcome_to  ;
	
	@FindBy (xpath  = "//span[@class='block min-w-0 max-w-[170px] truncate py-[2.5px] text-[14px] leading-none font-bold text-ink']") private List <WebElement> GetDihesName ;
	
	@FindBy (xpath  = "//span[@class=\"text-label text-ink\"]") private List <WebElement> DishsPrice  ;


	@FindBy (xpath = "//h2[@id=\"radix-_r_2u_\"]") private WebElement SlectedDish;
	
	
	@FindBy (xpath = "//span[text()='Start Order']") private WebElement StartOrder ;
	

	public  PlaceOrder (WebDriver driver ) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
		this.driver = driver ;

	}
	
	public void is_StoreAllDish () {
				
		for (int i = 0; i < GetDihesName.size(); i++) {

		    // Get Dish Name
		    String Act_Dish = GetDihesName.get(i).getText().trim();

		    // Get Dish Price
		    String Act_Price = DishsPrice.get(i).getText().trim();

		    // Print Dish Name and Price
		    System.out.println("Dish Name: " + Act_Dish
		            + " || Dish Price: " + Act_Price);
		}
			
	}
	
	public void is_SingleDishOrder() throws InterruptedException {
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions(driver);

		String Exp_Dish = "Mini Veg Combo";
		String Exp_Price = "₹260";
		
		String Act_Dish = "" ;
		String Act_Price = "" ;
		
		boolean dishFound = false;

		for (int i = 0; i < GetDihesName.size(); i++) {

		     Act_Dish = GetDihesName.get(i).getText().trim();
		     Act_Price = DishsPrice.get(i).getText().trim();

		    if (Act_Dish.equalsIgnoreCase(Exp_Dish)
		            && Act_Price.equalsIgnoreCase(Exp_Price)) {

		        WebElement dish = GetDihesName.get(i);

		        js.executeScript(
		            "arguments[0].scrollIntoView({block:'center'});", dish);

		        WebDriverWait wait =
		                new WebDriverWait(driver, Duration.ofSeconds(120));

		        wait.until(ExpectedConditions.visibilityOf(dish));

		        actions.moveToElement(dish).click().perform();

		        System.out.println("Dish clicked: " + Act_Dish);

		        dishFound = true;
		        break;
		    }
		}

		Assert.assertTrue(dishFound, "Expected dish not found!");
		
		
		expliciteWait(driver, SlectedDish);
		Assert.assertTrue(SlectedDish.isDisplayed());
		String dishSelected = SlectedDish.getText().trim();
		
		System.out.println("Detial Popup Dish Name :" + dishSelected);
		
		
		Assert.assertEquals(Act_Dish , dishSelected);
		
		Thread.sleep(3000); 
		
		
	}
		
		
		
}
