package TestComponents;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Upload_File {
	@Test
	public void upload_file() throws AWTException {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"\\drivers\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://blueimp.github.io/jQuery-File-Upload/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	//driver.findElement(By.xpath("//span[text()='Add files...']")).click();
	driver.findElement(By.xpath("//span[@class='btn btn-success fileinput-button']")).click();
	String filepath1="C:\\Users\\Ramesh Talekar\\Downloads\\PAN card.jpg";
	String filepath2="C:\\Users\\Ramesh Talekar\\Downloads\\Ramesh_Talekar.pdf";
	String filepath="\""+filepath1+"\""+"\""+filepath2+"\"";
	StringSelection st=new StringSelection(filepath);
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(st, null);
	Robot r=new Robot();
	r.setAutoDelay(2000);
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	
	r.keyRelease(KeyEvent.VK_CONTROL);
	r.keyRelease(KeyEvent.VK_V);
	
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
	
	}
}
