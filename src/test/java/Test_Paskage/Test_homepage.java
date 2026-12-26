package Test_Paskage;

import org.testng.annotations.Test;

import base_pkg.Base_class;

public class Test_homepage extends Base_class {
	
	@Test(priority=1)
	public void methodescroll() throws Exception
	{
		
		homebutt.scrolldownmet();
	}

	@Test(priority=2)
	public void optionsselecgt() throws Exception
	{
		
		homebutt.homepage_methodes();
	}
	

	@Test(priority=3)
	public void methodescrolldown() {
		
		homebutt.sortmethode();
	}
	
	
	
	@Test(priority=4)
	public void methodescrolldown22() throws Exception
	{
		
		homebutt.scrolldownmet2();
	}
	

	@Test(priority=5)
	public void methodescrolldown33() throws Exception
	{
		
		homebutt.scrolldownmet3();
	}
	
	@Test(priority=6)
	public void bookselectdone()
	{
		
		homebutt.bookclick();
	}
	
	
	

	
	
	

}
