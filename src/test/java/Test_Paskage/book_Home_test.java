package Test_Paskage;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_pkg.Base_class;

public class book_Home_test extends Base_class{
	
	@Test(priority=1)
	public void increasequqntity()
	{
		
		
		bookpage.book_quantity_add();
	}
	
	@Test(priority=2)
	public void Verifyincreasequqntity()
	{
		
		
		String actualqu=bookpage.quantity_Checker();
		String expectedqu="2";
		
		Assert.assertEquals(actualqu,expectedqu,"book quantity is not increased");
		System.out.println("book quantity is 2");
		
		
		
	}	
	@Test(priority=3)
	public void bookpageend()
	{
		
		bookpage.addtocart();
		bookpage.navigateback();

	}
	@Test(priority=4)
	public void displaychecker()
	{
		
		boolean actual=bookpage.cartdis();
		Assert.assertTrue(actual,"cart is not displayed");
		System.out.println("cart is displayed");

	}
	
	@Test(priority=5)
	public void newbookselect() throws Exception
	{
		Thread.sleep(2000);
		
		bookpage.sortdropdownclick2();

	}
	

	@Test(priority=6)
	public void theactionclassdone() throws Exception 
	{
		
		bookpage.actiontake();
		
		

	}
	
	
	@Test(priority=7)
	public void urlbrokenornot() throws Exception
	{
		
		bookpage.gettingthecurrenturl();
		
		

	}
	

}
