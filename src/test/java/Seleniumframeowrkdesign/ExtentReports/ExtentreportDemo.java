package Seleniumframeowrkdesign.ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentreportDemo {
	ExtentReports extent;

	@BeforeTest
	public void config() {

		String path = System.getProperty("user.dir") + "\\Reports\\index.html";
		ExtentSparkReporter Esr = new ExtentSparkReporter(path);
		Esr.config().setReportName("Web automation results");
		Esr.config().setDocumentTitle("Test results");
		extent = new ExtentReports();
		extent.attachReporter(Esr);
		extent.setSystemInfo("Tester", "Nagendra kumar");

	}

	@Test
	public void Demo() {

		extent.createTest("Demo");
//		System.setProperty("webdriver.chrome.driver",
//				"/Users/raoma/Downloads/Nagendra-selenium/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());

		driver.close();
		// test.fail("result do nt match");
		extent.flush();
	}

}
