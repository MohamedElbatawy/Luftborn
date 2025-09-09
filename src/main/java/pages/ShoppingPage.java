package pages;


import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.PageBases;

public class ShoppingPage extends PageBases {

	public ShoppingPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	

	@FindBy(id = "gh-logo")
	WebElement ebayLogo;

	@FindBy(id = "gh-ac")
	WebElement searchEditText;
	
	@FindBy(id = "gh-search-btn")
	WebElement searchButton;

	

	public void checkCorrectLanding() 
	{
		WebElement logo= wait.until(ExpectedConditions.visibilityOf (ebayLogo));
		assertEquals(logo, true);
	}
	
	public void searching(String searchKey) 
	{
		setTextElementText(searchEditText, searchKey);
		clickButton(searchButton);
		
	}
	
	

	

}
