package org.mobileautomation.pageObject;


import org.mobileautomation.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;

public class StoresPage extends AndroidActions{

	AndroidDriver driver;
	
	
	public StoresPage(AndroidDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="cm.aptoide.pt:id/skip_button")
	private WebElement Skipcta;
	
	@FindBy(id="cm.aptoide.pt:id/action_stores")
	private WebElement Stores;
	
	
	
	public void skipcta()
	{
		Skipcta.click();
	}
	
	public void StorePage()
	{
		Stores.click();
	}
	
	
	
	
}
