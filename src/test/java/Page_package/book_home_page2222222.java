package Page_package;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class book_home_page2222222 {
	
	
	WebDriver driver;
	@FindBy(xpath="	//*[@id=\"root\"]/main/div[2]/div[2]/div[1]/div[1]/button\r\n"+ "")WebElement wishlist;
	@FindBy(xpath="	//*[@id=\"root\"]/main/div[2]/div[2]/div[1]/div[2]/a\r\n"+ "")WebElement bookclickremco;
	@FindBy(xpath="/html/body/div[1]/main/main/div[2]/div[2]/div[5]/button[1]")WebElement addtocarttt;
	@FindBy(xpath="//*[@id=\"mainHeader\"]/div[2]/div[2]/a[2]")WebElement cartbutton;

	String parenttab;

	WebDriverWait wait;

	
	
	public book_home_page2222222(WebDriver driver) {
		this.driver=driver;
		 wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		PageFactory.initElements( driver,this);
	}
	
	public void parenttab()
	{
	     parenttab = driver.getWindowHandle();

	}
	
	public void newtab() {
		

		
		String currenturl=driver.getCurrentUrl();
		

		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get(currenturl);
		
		
	
				
	}
	
	public void bookwishlist()
	{
		wait.until(ExpectedConditions.elementToBeClickable(wishlist)).click();

		wait.until(ExpectedConditions.elementToBeClickable(bookclickremco)).click();
		
	}
	
	public void newtab222()
	{
		String exixtingurl=driver.getCurrentUrl();
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get(exixtingurl);
		
		
		   System.out.println("Displayed: " + addtocarttt.isDisplayed());
		    System.out.println("Enabled: " + addtocarttt.isEnabled());
		    
		    if (addtocarttt.isEnabled()) {
		        addtocarttt.click();
		        System.out.println("Add to Cart button is enabled and clicked.");
		    } else {
		        System.out.println("Add to Cart button is disabled.");
		    }
		    
		    
		//wait.until(ExpectedConditions.elementToBeClickable(addtocarttt)).click();

	    System.out.println("Total tabs/windows: " + driver.getWindowHandles().size());

		
		
		
	}
	
	public void returntab() throws Exception
	{
		Thread.sleep(3000);
		
		   Set<String> windowss = driver.getWindowHandles();

	         ArrayList<String> tabss = new ArrayList<>(windowss);
	         
	         driver.switchTo().window(tabss.get(1));
	         
	         
	         
	         
	         
	}
	public void parenttabreturn() throws Exception {

	    

	    driver.switchTo().window(parenttab);
	    driver.navigate().refresh();

	    File s = ((TakesScreenshot) driver)
	            .getScreenshotAs(OutputType.FILE);

	    FileHandler.copy(s, new File(
	        "C:\\Users\\USER\\OneDrive\\Pictures\\luminarproject screenshot\\bookscreenshot1.png"
	    ));
	    
	    cartbutton.click();
	    
	}

	}


