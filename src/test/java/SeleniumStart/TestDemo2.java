package SeleniumStart;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestDemo2 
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
	
	@Test(priority = 3)
	public void dragandDrop()
	{
		w.get("https://demoqa.com/droppable");
		
		JavascriptExecutor js = (JavascriptExecutor) w;
		js.executeScript("window.scrollBy(0, 500)");
		
		WebElement dragable = w.findElement(By.xpath("//div[contains(@id,'draggable')]"));
		WebElement dropable =w.findElement(By.xpath("//div[@id='simpleDropContainer']/div[2]/p"));
		
		Actions ac = new Actions(w);
		ac.dragAndDrop(dragable, dropable).build().perform();
				
	}
	
	@Test(priority = 2)
	public void fileupload()
	{
		w.get("https://demoqa.com/automation-practice-form");
		w.findElement(By.xpath("//input[@id='uploadPicture']")).sendKeys("C:\\Users\\koush\\OneDrive\\Desktop\\doc.txt");
	}
	

	@AfterTest()
	public void terminate()
	{
		w.quit();
	}
	
	
	
	
}
