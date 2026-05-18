package AppsJourney;

import java.io.FileInputStream;
import java.io.IOException;

import java.time.Duration;
import java.util.Properties;

import org.mobileautomation.pageObject.AppsPage;
import org.mobileautomation.pageObject.EditorialPage;
import org.mobileautomation.pageObject.OnboardingPage;
import org.mobileautomation.pageObject.StoresPage;
import org.mobileautomation.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;


public class BaseTest extends AppiumUtils{
	
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public AppsPage apps;
	
	@BeforeClass
	public void ConfigureAppium() throws IOException
	{
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//main//java//org//mobileautomation//resources//data.properties");
		prop.load(fis);
		String ipaddress=prop.getProperty("ipAddress");
		String port=prop.getProperty("port");
		service=startAppiumServer(ipaddress,Integer.parseInt(port));
		UiAutomator2Options options=new UiAutomator2Options();
		
		options.setDeviceName(prop.getProperty("AndroidDeviceName"));
		//options.setChromedriverExecutable("C://Users//tmuke//Downloads//chromedriver_win32");
		//options.setApp("C://f-drive//eclipseworkspace//Appium//src//test//java//resources//ApiDemos-debug.apk");
		options.setApp(System.getProperty("user.dir")+"//src//test//java//resources//solomerce-apps.apk");
		//options.setApp("C://f-drive//eclipseworkspace//Appium//src//test//java//resources//marketsuat561.apk");
		driver=new AndroidDriver(service.getUrl(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		apps=new AppsPage(driver);
	}
	
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
		service.stop();
	}
	

}
