package Page_package;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_Page {
WebDriver driver;

@FindBy(xpath="//*[@id=\"email\"]")WebElement email;
@FindBy(xpath="//*[@id=\"loginPassword\"]")WebElement password;
@FindBy(xpath="//*[@id=\"root\"]/main/div[2]/div/div[2]/div/form/button\r\n"+ "")WebElement signup;
public Login_Page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements( driver,this);
			
	
	
}


public void loginmethods(String emailid, String pass)
{
	
	  WebDriverWait wait = new WebDriverWait(
		        driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.visibilityOf(email));
		    email.clear();
		    email.sendKeys(emailid);

		    wait.until(ExpectedConditions.visibilityOf(password));
		    password.clear();
		    password.sendKeys(pass);

		    signup.click();
}




}
