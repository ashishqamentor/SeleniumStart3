package SeleniumStart;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestngDemo
{
	WebDriver w;
		
	@BeforeTest()
	public void initialize()
	{
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--incognito");
		w =  new ChromeDriver(op);
		w.manage().window().maximize();
		w.manage().deleteAllCookies();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Parameters({"a" ,"visible","value"})
	@Test(priority = 1)
	public void selectEx(int i, String visible,String value)// 
	{
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement ele=     w.findElement(By.xpath("//select"));
		Select s = new Select(ele);
		s.selectByIndex(i);
		s.selectByVisibleText(visible);//Option3
		s.selectByValue(value);	//option1
	}
	
	
	
	@Parameters({"country"})
	@Test(priority = 4)
	public void dynamicDropDown(String country) throws Exception
	{
		w.get("https://rahulshettyacademy.com/dropdownsPractise/");
		w.findElement(By.xpath("//input[contains(@id,'autosuggest')]")).sendKeys("in");
		Thread.sleep(2000);
		
		List<WebElement> list =    w.findElements(By.xpath("//li[contains(@class,'ui-menu-item')]"));  ////li[@role='presentation']

		for(WebElement temp:list)
		{
			String countryname =temp.getText();
			if(countryname.equalsIgnoreCase(country))
			{
				temp.click();
				break;
			}
			
		}
		
	}	
	
	
	@AfterTest()
	public void terminate()
	{
		w.quit();
	}
	
	
	
	
	
	

}
