package TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import pageObject.LoginPage;

public class BasetestPra {
	
	public WebDriver driver;
	public LoginPage loginpage;
	
	
	public WebDriver initializedriver() throws IOException {
		Properties prop=new Properties();
		//Properties file path
		String filepath="C:\\Users\\Ramesh Talekar\\eclipse-workspace\\SeleniumJava\\src\\main\\java\\resources\\GlobalData.properties";
		FileInputStream fis=new FileInputStream(filepath);
		prop.load(fis);
		String browserName=System.getProperty("browser")!=null?System.getProperty("browser"):prop.getProperty("browser");
		//String browserName=prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"\\drivers\\chromedriver.exe");
		    driver=new ChromeDriver();	
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		}else if(browserName.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "edge driver path");
			driver=new EdgeDriver();
		}else if(browserName.equalsIgnoreCase("firefox")){
			System.setProperty("webdriver.gecko.driver", "gecko driver path");
			driver=new FirefoxDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		return driver;
	}
	
	
	public LoginPage launchApplication() throws IOException {
		driver=initializedriver();
		loginpage=new LoginPage(driver);
		loginpage.goTo();
		return loginpage;
	}
	
	public static JsonNode readdata() throws IOException {
		ObjectMapper mapper=new ObjectMapper();
		File file=new File(System.getProperty("user.dir")+"\\src\\test\\java\\data\\submitOrder.json");
		JsonNode da=mapper.readTree(file);
		return da;
	}
	
	public static String getScreenshot(String TestCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(System.getProperty("user.dir")+"\\reports\\Screenshots\\"+TestCaseName+".png");
		FileUtils.copyFile(src,dest);
		return System.getProperty("user.dir")+"\\reports\\Screenshots\\"+TestCaseName+".png";
	}

	public void refreshPage() {
		driver.navigate().refresh();
	}
	
}
