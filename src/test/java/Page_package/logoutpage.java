package Page_package;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class logoutpage {
WebDriver driver;

@FindBy(xpath="//*[@id=\"mainHeader\"]/div[1]/div/div[2]/div/button\r\n"+ "")WebElement logoutbutton;

@FindBy(xpath="//*[@id=\"mainHeader\"]/div[2]/a/img\r\n"+ "")WebElement image;
@FindBy(xpath="//*[@id=\"mainHeader\"]/div[1]/div/div[2]/a\r\n"+ "")WebElement loginregister;



public logoutpage(WebDriver driver) {

	this.driver=driver;
	PageFactory.initElements(driver,this);		
	}


public void imagecomparison() {
	
	String actimgaddress=image.getAttribute("src");
	System.out.println("image address"+actimgaddress);
	
	String expectaddress="https://dcbookstore.com/assets/DC_BOOKS_LOGO_261x92.png";
	
	Assert.assertEquals(actimgaddress, expectaddress);
	
	System.out.println("the image matches");
	
}

public void logoutbut() {
	
	String currenturl=driver.getCurrentUrl();
	
	logoutbutton.click();
	
	String urlafterlogout=driver.getCurrentUrl();
	
	Assert.assertEquals(currenturl, urlafterlogout,"logout successfull");
	
	System.out.println("the site is on the same cart page");
	
	
	String buttonname=loginregister.getText();
	
	
	String expectbuttonname="Login / Register";
	
	Assert.assertEquals(buttonname, expectbuttonname,"logout not successful");
	
	System.out.println("logout successful");

	
	

	
	
}
}
