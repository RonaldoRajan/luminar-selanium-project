package Page_package;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Home_page {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"new-releases\"]/div/div[3]/a")WebElement view_all_newrelease;
	@FindBy(xpath="	//*[@id=\"filterBar\"]/div/div[2]/select\r\n"+ "")WebElement all_anguage_dropdown;
	@FindBy(xpath="	//*[@id=\"filterBar\"]/div/div[3]/select\r\n"+ "")WebElement price_dropdown;
	@FindBy(xpath="	//*[@id=\"filterBar\"]/div/div[4]/select\r\n"+ "")WebElement formats_dropdown;
	@FindBy(xpath="	//*[@id=\"plSort\"]\r\n"+ "")WebElement sortbyclickdropdown;
	@FindBy(xpath="	//*[@id=\"root\"]/main/div[3]/div[2]/div[1]/div[2]/a\r\n"+"")WebElement Pracheena_Poorva_book;

	
public Home_page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
public void scrolldownmet() throws Exception
{
	Thread.sleep(3000);
	JavascriptExecutor js=((JavascriptExecutor)driver);
	js.executeScript("scrollBy(0,700)");
}



public void homepage_methodes() throws Exception
{
	
	WebDriverWait wait =
		    new WebDriverWait(driver,Duration.ofSeconds(15));

		wait.until(ExpectedConditions.elementToBeClickable(view_all_newrelease));
	view_all_newrelease.click();
	all_anguage_dropdown.click();
	Thread.sleep(1000);
	Select obj=new Select(all_anguage_dropdown);
	obj.selectByVisibleText("Malayalam");
	
	
	
	price_dropdown.click();
	Thread.sleep(1000);
	Select obj1=new Select(price_dropdown);
	obj1.selectByVisibleText("Above ₹500");
	
	
	formats_dropdown.click();
	Thread.sleep(1000);
	Select obj2=new Select(formats_dropdown);
	obj2.selectByValue("all");
	
	//formats_dropdown.sendKeys(Keys.ESCAPE);
	formats_dropdown.click();	
}

public void sortmethode()
{
	
	sortbyclickdropdown.click();
	Select obj3=new Select( sortbyclickdropdown);
	obj3.selectByVisibleText("Top Rated");

}



public void scrolldownmet2() throws Exception
{
	Thread.sleep(3000);
	JavascriptExecutor js=((JavascriptExecutor)driver);
	js.executeScript("scrollBy(0,700)");
}

public void scrolldownmet3() throws Exception
{
	Thread.sleep(3000);
	JavascriptExecutor js=((JavascriptExecutor)driver);
	js.executeScript("scrollBy(0,-700)");
}

public void bookclick()
{
	WebDriverWait wait1 =
		    new WebDriverWait(driver,Duration.ofSeconds(15));
	wait1.until(ExpectedConditions.elementToBeClickable(Pracheena_Poorva_book));

	Pracheena_Poorva_book.click();
	String bookname=driver.getTitle();
	System.out.println(bookname);
	String currenturl=driver.getCurrentUrl();
	System.out.println(currenturl);
	
	
	String expurl="https://dcbookstore.com/books/pracheena-poorva-madhyakala-indiacharithram";
	
	Assert.assertEquals(currenturl, expurl);
	System.out.println("success");

}




}
