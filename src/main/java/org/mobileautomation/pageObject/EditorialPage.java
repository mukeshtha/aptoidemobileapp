package org.mobileautomation.pageObject;


import org.mobileautomation.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;

public class EditorialPage extends AndroidActions{

	AndroidDriver driver;
	
	
	public EditorialPage(AndroidDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="cm.aptoide.pt:id/skip_button")
	private WebElement Skipcta;
	
	@FindBy(id="cm.aptoide.pt:id/action_curation")
	private WebElement Editorial;
	
	
	
	public void skipcta()
	{
		Skipcta.click();
	}
	
	public void EditorialPage()
	{
		Editorial.click();
		scrollToEndAction();
		
	}
	
	
	
	
}
