package onboardingJourney;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.mobileautomation.pageObject.EditorialPage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class OnboardingPageTest extends BaseTest {
	
	@Test(dataProvider = "getData")
	public void OnboardinjourneyTest(HashMap<String, String> input) throws InterruptedException {
		
		onboard.skipcta();
		onboard.scrollingpage();
		onboard.Editorial();
		onboard.Stores();
		onboard.Apps();
		//onboard.Search();
		/*
		 * HomePage homepage=onboard.setOtp(); homepage.closeStorycta();
		 * homepage.pocketinsuranceviewallcta();
		 * homepage.scrollToText("EXPLORE MORE LOANS"); homepage.exploreMoreLoancta();
		 */
		
		   Thread.sleep(2000);
	} 
		  
	 @DataProvider 
	 public Object getData() throws IOException {
	 List<HashMap<String,String>> data=getJsonData(System.getProperty("user.dir")+"//src//test//java//org//mobileautomation//testdata//userdata.json");
	 return new Object[][] {{data.get(0)}}; 
	 }
	 
	
	
}
