package pageObjects.android;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class LoginPage {
	
	AndroidDriver driver;
	
	public LoginPage(AndroidDriver driver)
	{
		this.driver =driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		
	}
	
	@AndroidBy(xpath="//android.widget.TextView[@text=\"Sign in to Polar Bank\"]")
	private WebElement UserName;
	
	@AndroidBy(xpath="//android.widget.TextView[@text=\"Password\"]")
	private WebElement Password;
	
	@AndroidBy(xpath="//android.widget.Button[@text=\"Sign In\"]")
	private WebElement SignInButton;
	
	public void SetUserName(String name)
	{
	  UserName.sendKeys(name);
	}
	
	public void SetPassword(String password)
	{
	  Password.sendKeys(password);
	}
	
	public void ClickSinIn()
	{
	  SignInButton.click();
	}
	
	public void setActivity()
	{
	  Activity activity = new Activity("com.example.android","com.example.android.ui.Activity");
	  ((JavascrpitExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of("intent","com.example/com.example.ui.Activity" ));
	  
	}
}
	

