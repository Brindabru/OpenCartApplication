package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	
	@BeforeClass (groups= {"Sanity", "Master", "Regression", "DataDriven"})
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException {
		
		FileReader file= new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		logger=LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) 
		{
			
			 DesiredCapabilities capability= new DesiredCapabilities();
			 
			 //os
			 if(os.equalsIgnoreCase("Windows")) 
			 {
				
				capability.setPlatform(Platform.WIN11);
			}
			else if (os.equalsIgnoreCase("mac")) 
			{
				
				capability.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("Not valid OS");
				return;
			}
		
			//browser
			switch(br.toLowerCase())
			{
			case "chrome": capability.setBrowserName("chrome"); break;
			case "edge": capability.setBrowserName("MicrosoftEdge"); break;
			default: System.out.println("No matching browser"); return;
			}
			driver=new RemoteWebDriver(new URL("http://192.168.29.243:4444/wd/hub"),capability);
		}
	
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
			
			switch (br.toLowerCase()) {
			
			case "chrome": driver= new ChromeDriver(); break;
			case "edge": driver = new EdgeDriver(); break; 
			case "firefox": driver = new FirefoxDriver(); break;
			default: System.out.println("Invalid browser name"); return;
			
			}
			
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL1"));
		driver.manage().window().maximize();
		
	}
	
    @AfterClass (groups= {"Sanity", "Master", "Regression", "DataDriven"})
	public void teardown() {
	
	driver.quit();
	}
    
    
	public String randomString() {
		
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomnumber() {
		
		String generatednum=RandomStringUtils.randomNumeric(10);
		return generatednum;
	}
	
	public String randomAlphanumeric() {
		
	 String alphanumeric=RandomStringUtils.randomAlphabetic(5)+RandomStringUtils.randomNumeric(3);
	 return alphanumeric;
	 
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}

}
