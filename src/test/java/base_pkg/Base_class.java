package base_pkg;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Page_package.Home_page;
import Page_package.Login_Page;
import Page_package.book_home_page;
import Page_package.book_home_page2222222;
import Page_package.logoutpage;

public class Base_class {

    public static WebDriver driver;

    public Login_Page logbut;
    public Home_page homebutt;
    public book_home_page bookpage;
    public book_home_page2222222 bookpage22;
    public logoutpage logout;

    // Extent Reports variables
    public static ExtentReports extent;
    public ExtentTest test;

    @BeforeTest
    public void appopening() {

        driver = new ChromeDriver();
        driver.get("https://dcbookstore.com/login");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @BeforeSuite
    public void reportSetup() {
        // Extent Reports initialization
        ExtentSparkReporter reporter =
                new ExtentSparkReporter("./Reports/DCBooksReport.html");

        reporter.config().setDocumentTitle("DC Books Automation Report");
        reporter.config().setReportName("Functional Testing");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Tester Name", "Ronaldo Rajan");
        extent.setSystemInfo("Browser Name", "Chrome");
        extent.setSystemInfo("OS", "Windows 11");
    }

    @BeforeClass
    public void callingpkg() {

        bookpage = new book_home_page(driver);
        logbut = new Login_Page(driver);
        homebutt = new Home_page(driver);
        bookpage22 = new book_home_page2222222(driver);
        logout = new logoutpage(driver);
    }

    // Create report entry for each test method
    @BeforeMethod
    public void startReport(Method method) {
        test = extent.createTest(method.getName());
    }

    // Capture test results
    @AfterMethod
    public void getResult(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test case failed: " + result.getName());
            test.fail(result.getThrowable());

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed: " + result.getName());

        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test Skipped: " + result.getName());
        }
    }

    // Save the report
    @AfterSuite
    public void endReport() {
        extent.flush();
    }

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public static WebDriver driver;
//	public Login_Page logbut;
//	public Home_page homebutt;
//	public book_home_page bookpage;
//	public book_home_page2222222 bookpage22;
//	public logoutpage logout;
//	
//	
//	@BeforeTest
//	public void appopening()
//	{
//		driver=new ChromeDriver();
//		driver.get("https://dcbookstore.com/login");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//			
//		
//	}
//	
//	@BeforeClass
//	public void callingpkg()
//	{
//		bookpage=new book_home_page(driver);
//		logbut=new Login_Page(driver);
//		homebutt=new Home_page(driver);
//		bookpage22=new  book_home_page2222222(driver);
//		logout=new logoutpage(driver);
//		
//	}
}
