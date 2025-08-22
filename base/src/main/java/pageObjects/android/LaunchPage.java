package pageObjects.android;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class LaunchPage {
	
	AndroidDriver driver;
	
	public LaunchPage(AndroidDriver driver)
	{
		this.driver =driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		
	}
	
	@AndoidFindBy(xpath="//android.widget.TextView[@text=\"Polar Bank\"]")
	private WebElement PolarBank;
	
	@AndoidFindBy(xpath="//android.widget.TextView[@text=\"Nexus Bank\"]")
	private WebElement NexusBank;
	
	public void SelectPolarBank()
	{
	  PolarBank.click();
	}
	
}
	

