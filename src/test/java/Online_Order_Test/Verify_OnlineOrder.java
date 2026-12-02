package Online_Order_Test;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import BaseClass.BaseClass;
import POM_CommanCode.LoginPage;
import POM_CommanCode.PlaceOrder;
import POM_CommanCode.ProfilePage;
import POM_DineInPetpooja.DinetableQR_URL;
import POM_DineInPetpooja.Hungerlevel;
import POM_OnlineOrderPetpooja.OnlineOrder_Petpooja_URL;
import UtilClass.UtilClass;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;

public class Verify_OnlineOrder {
	
	WebDriver driver ;
	
	OnlineOrder_Petpooja_URL  online ;
	LoginPage lp ;
	
	PlaceOrder po ;
	ProfilePage pp ;
	
	
	
	ExtentHtmlReporter htmlReporter;
	ExtentReports report;
	ExtentTest test;

	
	  @BeforeClass
	  public void beforeClass() {
		  WebDriverManager.chromedriver().setup();
		  driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  
		  htmlReporter = BaseClass.gethtmlReporter();
	      report = BaseClass.getExtentReports();
	      test = BaseClass.getTestForReproter("Verify_TesT");
		     
	  }
	  
	  @BeforeMethod
	  public void beforeMethod() {
		  online = new OnlineOrder_Petpooja_URL (driver) ;
		  po = new PlaceOrder(driver);
		  lp = new LoginPage(driver) ;
		  
		    
	  }
	  
	  @Test(priority=0)
	  public void Test1() throws InterruptedException {
		  online.is_OnlineOrder_PetPooja_QRURL();
		  online.is_WelcomeTO_screen();
		  online.is_hungry();
		  online.is_Eat_type();
		  online.is_See_the_menu_Button();
		   
		  Thread.sleep(2000);
		  
		  System.out.println("Welcome to Resturen ");
		   
	  }
	  
	  

	  @Test(priority=1)
	  public void Userloging_Test() throws InterruptedException {
		  
		  pp.is_ProfileIcon();
		 
		  lp.is_loginButtonClick();
		  
		  lp.Is_EnterMobileNumber();
		  
		  lp.is_EnterOTPnumber();
		  
		 // lp.loginPopup("7768868513");
		  
	  }
	  
	  
	  
	  
	  @AfterMethod
	  public void afterMethod(ITestResult result) throws IOException {
		  if(result.getStatus() == ITestResult.SUCCESS){
				test.log(Status.PASS, "Test is passed " + result.getName());
			}
			else {
				String path = online.getScreenShot(driver, result.getName());
				test.log(Status.FAIL, "Test is failed " + result.getName(), 
				MediaEntityBuilder.createScreenCaptureFromPath(path).build());
			}  	
		  
	  } 
	
	  @AfterClass
	  public void afterClass() {
		  driver.close();
		  driver.quit();
	  }

}
