package Test_Paskage;

import org.testng.annotations.Test;

import base_pkg.Base_class;

public class logouttest  extends Base_class{
	
	@Test(priority=1)
	public void imagecompari() {
		logout.imagecomparison();
		
		
	}
	
	@Test(priority=2)
	public void logoutfunction() {
		logout.logoutbut();
		
		
	}
	

}
