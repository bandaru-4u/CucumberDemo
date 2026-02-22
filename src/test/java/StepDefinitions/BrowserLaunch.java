package StepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.Before;

public class BrowserLaunch extends Base {
	
	@Before
	public void setUp() throws IOException
	{
		FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
		Properties prop = new Properties();
		prop.load(fis);
		driver = launchDriver(prop.getProperty("browser"));
		driver.manage().window().maximize();
	}

	public WebDriver launchDriver(String browserName)
	{
		switch(browserName)
		{
		case "chrome": return new ChromeDriver();
		case "firefox": return new FirefoxDriver();
		default: return new EdgeDriver();
		}
		
	}
	
}
