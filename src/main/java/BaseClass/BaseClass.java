package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	// Git	repo = https://github.com/QaPramod1999/com.virtualkart.git
	
	public static WebDriver firefoxDriver() throws InterruptedException {
			
			     
			    WebDriverManager.firefoxdriver().setup();
				WebDriver driver = new FirefoxDriver();
				driver.manage().window().maximize();
				Thread.sleep(1000);
				return driver; 
				
		}
	
		static ExtentHtmlReporter htmlReporter;
		static ExtentReports report;
		static ExtentTest test;
	
	public static ExtentTest getTestForReproter(String useCase) {
		return test=report.createTest(useCase);
		
	}
	public static ExtentHtmlReporter gethtmlReporter() {
		if(htmlReporter==null) {
			htmlReporter = new ExtentHtmlReporter("ExtentReporter.html");
		}
		return htmlReporter;	
	}
	
	public static ExtentReports getExtentReports() {
		
		if(report==null) {
			report = new ExtentReports();
			report.attachReporter(htmlReporter);
		}
		
		return report;
	}

}
