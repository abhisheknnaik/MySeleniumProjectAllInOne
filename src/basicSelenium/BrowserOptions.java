package basicSelenium;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxProfile;

import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

public class BrowserOptions {
	@Test
	public void incognitoMode() {
		ChromeOptions options = new ChromeOptions();

		// Enable Incognito mode
		options.addArguments("--incognito");

		// Launch Chrome
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.google.co.in/");
		driver.manage().window().maximize();
	}

	// @Test
	public static WebDriver ieBrowser() {
		System.setProperty(
				"webdriver.ie.driver",
				"G:/Selenium All in one/drivers/IEDriverServer.exe"
		);

		InternetExplorerOptions options =
				new InternetExplorerOptions();

		options.requireWindowFocus();

		WebDriver driver = new InternetExplorerDriver(options);
		driver.get("https://www.google.co.in/");
//		driver.manage().window().maximize();
		return driver;
	}

	public void firefoxProfile() {
		// Launch Firefox browser
		WebDriver driver = new FirefoxDriver();
	}

	// @Test
	public void setBrowserLanguage() {
		// Launch Firefox browser
		WebDriver driver = new FirefoxDriver();
		driver.get("http://www.makemytrip.com/");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		// get browser name
		System.out.println(js.executeScript("return navigator.appCodeName"));
		System.out.println(js.executeScript("return navigator.userAgent;"));
		driver.quit();
	}
}
