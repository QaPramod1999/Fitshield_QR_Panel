package QR;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import BaseClass.BaseClass;
import POM_CommanCode.WelcomePage;
import POM_DineInPetpooja.DinetableQR_URL;
import POM_DineInPetpooja.Hungerlevel;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;

public class Verify_Dine_petpooja {
	
	WebDriver driver ;
	
	DinetableQR_URL lp ;
	Hungerlevel hl ;
	
	WelcomePage wp ;
	
	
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
		  lp = new DinetableQR_URL (driver) ;
		  hl = new Hungerlevel(driver);
		  
		  wp = new WelcomePage(driver);
	  }
	  
	  @Test(priority=1)
	  public void TablePage_Test1() throws InterruptedException {
		  lp.is_QR_dine_URL();
		  lp.is_fitshiled_dine_in_restauarant_name();
		  lp.is_TableNumber();
		  lp.is_StartOrder();
		 
	  }
	  

	  @Test(priority=1)
	  public void WelcomePage_Test2() throws InterruptedException {
		  
		  wp.is_WelcomeTO_screen();
		  wp.is_hungry();
		  wp.is_Eat_type();
		  wp.is_See_the_menu_Button();
	  }
	  
	  
	  
	  @AfterMethod
	  public void afterMethod(ITestResult result) throws IOException {
		  if(result.getStatus() == ITestResult.SUCCESS){
				test.log(Status.PASS, "Test is passed " + result.getName());
			}
			else {
				String path = lp.getScreenShot(driver, result.getName());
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
