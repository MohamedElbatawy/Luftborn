package test;



import org.testng.annotations.Test;

import base.TestBase;
import data.Loadproperties;
import pages.ShoppingPage;
import pages.SearchResultPage;

public class EbayShopping extends TestBase {
	
	
	ShoppingPage shoppingPageObject;
	SearchResultPage searchResultObject; 
	
	String searchkeyValue=Loadproperties.userData.getProperty("searchKey");
	

	@Test(priority = 1, alwaysRun = true)
	public void laningPageTest() throws InterruptedException {
		
		shoppingPageObject =new ShoppingPage(driver);
		shoppingPageObject.checkCorrectLanding();
		
	}
	
	@Test(priority = 2, alwaysRun = true)
	public void searchOnProuct() {
		shoppingPageObject =new ShoppingPage(driver);
		shoppingPageObject.searching(searchkeyValue);
		
	}
	
	@Test(priority = 3, alwaysRun = true)
	public void vslidateOSearchResults() {
		searchResultObject =new SearchResultPage(driver);
		searchResultObject.validateSearchResult();
		
	}



	
	
	
	
	
	
	
}

