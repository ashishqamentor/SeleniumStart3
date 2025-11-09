package DataReading;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class datareadingEx 
{
	//gobal
	WebDriver w;

	@BeforeTest
	public void initialize() throws Exception
	{
		FileInputStream fis = new FileInputStream("./Data/config.properties");
		Properties p = new Properties();
		p.load(fis);
				
		String browsername= p.getProperty("browser");
		String mode = p.getProperty("mode");
				
		if(browsername.equalsIgnoreCase("chrome"))
		{
			ChromeOptions op = new ChromeOptions();
			op.addArguments("incognito");
			op.addArguments(mode);
			w = new ChromeDriver(op);
		}
		if(browsername.equalsIgnoreCase("edge"))
		{
			EdgeOptions op = new EdgeOptions();
			op.addArguments("inprivate");
			op.addArguments(mode);
			w= new EdgeDriver(op);
			
		}
		
		w.manage().window().maximize();
		w.manage().deleteAllCookies();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}

	@Test(enabled = false)  // IV how you skip test
	public  void dynamicDropDown2() throws Exception 
	{
		w.get("https://www.foundit.in/");
		w.findElement(By.xpath("//input[contains(@id,'heroSectionDesktop-skillsAutoComplete--input')]")).sendKeys("man");
		Thread.sleep(3000);
		List<WebElement> list = w.findElements(By.xpath("//div[@id='searchDropDown']/ul/li/span"));
		for(WebElement temp :list)
		{
			String search = temp.getText();
			System.out.println(search);
			
			if(search.equalsIgnoreCase("Assistant Manager in Designation"))
			{
				temp.click();
				break;
			}
		}
	}	

	@Test
	public void selectEx()
	{
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement ele=     w.findElement(By.xpath("//select"));
		Select s = new Select(ele);
		s.selectByIndex(2);
		s.selectByVisibleText("Option3");
		s.selectByValue("option1");	
	}
	
	
	@AfterMethod
	public void screenshot() throws Exception
	{
		TakesScreenshot ts = (TakesScreenshot)w;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/temp.png");
		Files.copy(src, dest);
		
	}
	
	
	@AfterTest
	public void terminate()
	{
		w.quit();
	}









}
