package Test_Paskage;

import org.testng.annotations.Test;

import base_pkg.Base_class;

public class book_home_test2222222 extends Base_class {
	
	@Test(priority=1)
	public void newtabb() {
		bookpage22.parenttab();
		bookpage22.newtab();
		
		
		
	}
	@Test(priority=2)
	public void wishlistanddetail() {
		
		
		bookpage22.bookwishlist();
		
		bookpage22.newtab222();
		
	}
	@Test(priority =3)
	public void returntoex() throws Exception
	{
		bookpage22.returntab();
		
		bookpage22.parenttabreturn();
	}
	

}
