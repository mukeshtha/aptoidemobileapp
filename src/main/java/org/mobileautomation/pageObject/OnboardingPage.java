package org.mobileautomation.pageObject;


import org.mobileautomation.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class OnboardingPage extends AndroidActions{

	
AndroidDriver driver;
	
	public OnboardingPage(AndroidDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="cm.aptoide.pt:id/skip_button")
	private WebElement Skipcta;
	
	@FindBy(id="cm.aptoide.pt:id/action_curation")
	private WebElement Editorial;
	
	@FindBy(id="cm.aptoide.pt:id/action_stores")
	private WebElement Stores;
	
	@FindBy(id="cm.aptoide.pt:id/action_apps")
	private WebElement Apps;
	
	@FindBy(id="cm.aptoide.pt:id/action_search")
	private WebElement Search;
	
	
	public void skipcta()
	{
		Skipcta.click();
	}
	
	public void scrollingpage()
	{
		scrollToEndAction();
	}
	
	public void Editorial()
	{
		Editorial.click();
	}
	
	public void Stores()
	{
		Stores.click();
	}
	
	public void Apps()
	{
		Apps.click();
	}
	
	public void Search()
	{
		Search.click();
	}
	
	public EditorialPage setOtp() throws InterruptedException
	{
		
		/*
		 * otp1.sendKeys("1"); otp2.sendKeys("2"); otp3.sendKeys("3");
		 * otp4.sendKeys("4"); otp5.sendKeys("5"); otp6.sendKeys("6");
		 */
		
		Thread.sleep(2000);
		return new EditorialPage(driver);
		
	}
	
	
	/*
	 * public void setActivity() throws InterruptedException { Activity activity=new
	 * Activity("com.androidsample.generalstore",
	 * "com.androidsample.generalstore.MainActivity");
	 * driver.startActivity(activity); }
	 */
	
	
	
	

}
