package org.mobileautomation.pageObject;


import org.mobileautomation.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;

public class SearchPage extends AndroidActions{

	AndroidDriver driver;
	
	
	public SearchPage(AndroidDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="cm.aptoide.pt:id/skip_button")
	private WebElement Skipcta;
	
	@FindBy(id="cm.aptoide.pt:id/action_search")
	private WebElement Search;
	
	@FindBy(id="cm.aptoide.pt:id/menu_item_search")
	private WebElement itemSearch;
	
	@FindBy(id="cm.aptoide.pt:id/search_suggestion_app_name")
	private WebElement firstoption;
	
	
	public void skipcta()
	{
		Skipcta.click();
	}
	
	public void SearchingPage()
	{
		Search.click();
		itemSearch.click();
		itemSearch.click();	
	}
	
	
	
	
}
