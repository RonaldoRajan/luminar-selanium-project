package Page_package;

import java.awt.Desktop.Action;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class book_home_page {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"qtyPlus\"]")WebElement book_Quantity_Plus;
	@FindBy(xpath="	//*[@id=\"addToCart\"]\r\n"+ "")WebElement book_Addto_Cart;
	@FindBy(xpath="	//*[@id=\"qtyInput\"]\r\n"+ "")WebElement quantity_Verification;
	@FindBy(xpath=	"	//*[@id=\"mainHeader\"]/div[2]/div[2]/a[2]\r\n"+ "")WebElement cartisdiaplayed;
	@FindBy(xpath="//*[@id=\"plSort\"]")WebElement sortbyclickdropdown2;
	@FindBy(xpath="//*[@id=\"root\"]/main/div[3]/div[2]/div[1]/a/div[1]")WebElement ramcoanandhibookaction;
	@FindBy(xpath="	//*[@id=\"mainHeader\"]/div[2]/div[1]/div/form/input\r\n"+ "")WebElement searchfieldforactionclass;
	@FindBy(xpath="	//*[@id=\"root\"]/main/main/div[2]/div[2]/h1\r\n"+ "")WebElement textselectforcopy;



	
	
	
	
	WebDriverWait wait;

	
	public book_home_page(WebDriver driver) {

	this.driver=driver;
	 wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	PageFactory.initElements(driver,this);		
	}
public void book_quantity_add()
{

	wait.until(ExpectedConditions.elementToBeClickable(book_Quantity_Plus )).click();

}
public String quantity_Checker()
{
	return quantity_Verification.getAttribute("value");
   
}


public void addtocart()
{
	
	wait.until(ExpectedConditions.elementToBeClickable(book_Addto_Cart )).click();


}
public void navigateback()
{
    driver.navigate().back();
    


}
public boolean cartdis()
{
	return cartisdiaplayed.isDisplayed();

}
public void sortdropdownclick2() throws Exception
{
	

	
	Thread.sleep(5000);
//	JavascriptExecutor js=((JavascriptExecutor)driver);
//	js.executeScript("scrollBy(0,-200)");
	
	Actions actt= new Actions(driver);
	actt.scrollToElement(sortbyclickdropdown2).perform();
	
	
    wait.until(ExpectedConditions.visibilityOf(sortbyclickdropdown2));

	wait.until(ExpectedConditions.elementToBeClickable(sortbyclickdropdown2 )).click();
    Select selobj=new Select(sortbyclickdropdown2 );
    selobj.selectByVisibleText("Best Sellers");
    
	//wait.until(ExpectedConditions.elementToBeClickable(sortbyclickdropdown2 )).click();

    
}

public void actiontake() throws Exception
{
	
	
	ramcoanandhibookaction.click();
	Actions act=new Actions(driver);
	//selecting
 
 	Thread.sleep(2000);

	act.moveToElement(textselectforcopy).click().click().click().perform();
     



	//and then copy


	act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
	
	//then paste
	Thread.sleep(2000);

	act.click(searchfieldforactionclass).keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	Thread.sleep(1000);
//	act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
	act.sendKeys(Keys.ENTER).perform();
	

	
}

public void gettingthecurrenturl() throws Exception
{
	{
		String url=driver.getCurrentUrl();
		URI obj =new URI(url);//to verify that the test is in link format 
		URL ob=obj.toURL();//The openConnection() method is available on the URL object.so that uri is again converting to url
		HttpURLConnection con = (HttpURLConnection) ob.openConnection();
		int responcecode = con.getResponseCode();
		System.out.println("responce code"+responcecode);
		
		if(responcecode==200)
		{
			System.out.println("link is valid");
			
		}
		else if(responcecode==400)
		{
			
			System.out.println("the code is invalid");
		}
		else
		{
			
			System.out.println("other response code");
		}
		
	}
}














}

