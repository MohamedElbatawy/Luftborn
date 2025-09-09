package pages;

import static org.testng.Assert.assertNotEquals;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import base.PageBases;

public class SearchResultPage extends PageBases {

	public SearchResultPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	
	@FindBy(xpath = "//img[@class='s-card__image']")
	List<WebElement> resultImage;
	
	@FindBy(xpath = "//div[@class='x-refine__item__title-container'][0]")
	WebElement mainFilterKey;
	
	@FindBy(xpath = "//input[@class='checkbox__control']")
	WebElement secondaryFilterKey;
	
	

//This Method is to validate and count the search results 
	public void validateSearchResult() 
	{
		int searchResultsCount=resultImage.size();
		System.out.println(searchResultsCount);
		assertNotEquals(searchResultsCount, 0);
	}
	
	public void filterResults() 
	{
		clickButton(mainFilterKey);
		clickButton(secondaryFilterKey);
		
	}

}
