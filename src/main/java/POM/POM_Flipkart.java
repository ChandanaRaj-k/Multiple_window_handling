package POM;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Generic_library.base_class;

public class POM_Flipkart extends base_class{
	
	public POM_Flipkart () {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//input[@placeholder='Search for Products, Brands and More']")
	private WebElement search_text;
	public void setSerachItem(String Search)
	{
		search_text.sendKeys(Search, Keys.ENTER);
	}
	
	@FindBy(xpath="(//div[@class='KzDlHZ'])[1]")
	private WebElement mobilePoco_click;
	public void setMobileClick()
	{
		mobilePoco_click.click();
	}
	
	@FindBy(xpath="(//div[@class='XQDdHH'])[1]")
	private WebElement ratings_click;
	public void setRatings()
	{
		ratings_click.click();
	}
}
