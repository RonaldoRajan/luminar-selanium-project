package Test_Paskage;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import utlisofexcel.excelutlis;

import base_pkg.Base_class;

public class Login_test  extends Base_class{
	 @DataProvider(name = "loginData")
	    public Object[][] loginData() throws Exception {

	        return excelutlis.getTestData(
	             "C:\\Users\\USER\\Desktop\\xlssheetforluminar\\login card.xlsx",
                 "login"
	        );
	    }

	    @Test(dataProvider = "loginData")
	    public void loginfilling(String email, String password) {

	        logbut.loginmethods(email, password);
	    }
	}


