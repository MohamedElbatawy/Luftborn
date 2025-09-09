package base;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


public class PageBases {

	public WebDriver driver;
	public WebDriverWait wait;


	// create a constructor to initialise the driver
	public PageBases(WebDriver driver ) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	
	}


	protected static void clickButton(WebElement button) 
	{

		button.click();
	}

	protected static void setTextElementText(WebElement textElement , String value) 
	{
		textElement.sendKeys(value);
	}

	


}
