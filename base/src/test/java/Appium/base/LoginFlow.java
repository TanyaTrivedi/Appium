package Appium.base;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class LoginFlow extends BaseTest {
	@Test()
	public void LoginTest() throws MalformedURLException, URISyntaxException, InterruptedException
	{
		LoginPage loginPage = new LoginPage(driver);
		LaunchPage launchPage = new LaunchPage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		launchPage.SelectPolarBank();
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"If you have any\"))"));
		
		WebElement Button = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Agree and continue\"]"));
		Button.isEnabled();
		Button.click();
		
		loginPage.SetUserName("forest1");
		loginPage.SetPassword("password123");
		loginPage.ClickSignIn();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		try {
			WebElement BlueButton = driver.findElement(AppiumBy.accessibilityId("bluetooth"));
			BlueButton.isDisplayed();
			return;
		    }catch (Exception e) {
		    System.out.println("Button not found" + e.getMessage());
		    return;
		    } 
		}	
	}

