package org.mobileautomation.pageObject;


import org.mobileautomation.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class LaunchPage extends AndroidActions{

	
AndroidDriver driver;
	
	public LaunchPage(AndroidDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="cm.aptoide.pt:id/skip_button")
	private WebElement skipbtn;
	
	
	
	public void skipLaunch()
	{
		skipbtn.click();
	}
	
	/*
	 * public void setActivity() throws InterruptedException { Activity activity=new
	 * Activity("com.androidsample.generalstore",
	 * "com.androidsample.generalstore.MainActivity");
	 * driver.startActivity(activity); }
	 */
	
	
	
	

}
