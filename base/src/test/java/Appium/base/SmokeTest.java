package Appium.base;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class SmokeTest extends BaseTest{
	
	@Test()
	public void AppiumTest() throws MalformedURLException, URISyntaxException
	{
		
		LaunchPage launchPage = new LaunchPage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		launchPage.SelectPolarBank();
	}
	
}
