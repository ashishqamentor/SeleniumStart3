package SeleniumStart;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Operation {

	static WebDriver w;

	@BeforeTest
	public void initialze() {
		String browser = "chrome";
		if (browser.contains("chrome")) // chrome=chrome as well as chromeheadless
		{
			ChromeOptions op = new ChromeOptions();
			op.addArguments("--incognito");

			if (browser.contains("headless")) {
				op.addArguments("headless");
			}

			w = new ChromeDriver(op);
		}
		if (browser.equalsIgnoreCase("edge")) {
			w = new EdgeDriver();
		}

		w.manage().window().maximize();
		w.manage().deleteAllCookies();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	//@Test(priority = 2)
	public void navigation() {
		w.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		w.navigate().to("https://rahulshettyacademy.com/dropdownsPractise/");
		w.navigate().back();
		w.navigate().forward();
		w.navigate().refresh();
		System.out.println("program completed");
	}

	//@Test(priority = 1)
	public void alertExample() {
		int n = 5;
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		w.findElement(By.xpath("//input[@placeholder='Enter Your Name']")).sendKeys("ashish");
		w.findElement(By.cssSelector("#confirmbtn")).click();
		Alert a = w.switchTo().alert();
		String textpopup = a.getText();
		System.out.println(textpopup);
		// a.accept() ; // ok, yes, accept ,approve
		a.dismiss(); // no, deny ,disapprove

		w.get("https://demoqa.com/alerts");
		JavascriptExecutor js = (JavascriptExecutor) w;
		js.executeScript("window.scrollBy(0, 500)");
		w.findElement(By.cssSelector("#promtButton")).click();
		a = w.switchTo().alert();
		a.sendKeys("ashish automation testing");
		a.accept();
		String messg = w.findElement(By.cssSelector(".text-success")).getText();
		System.out.println(messg);

	}

	//@Test(priority = 3)
	public void selectEx() {
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement ele = w.findElement(By.xpath("//select"));
		Select s = new Select(ele);
		s.selectByIndex(2);
		s.selectByVisibleText("Option3");
		s.selectByValue("option1");
	}

	@Test
	public void stale()
	{
		w.get("https://www.google.com");
		WebElement searchBox = w.findElement(By.name("q"));
		w.navigate().refresh();
		try 
		{
			// Trying to interact with the element after a page refresh
			searchBox.sendKeys("This will throw a StaleElementReferenceException");
			
		} catch (org.openqa.selenium.StaleElementReferenceException e) 
		{
			System.out.println("Caught StaleElementReferenceException: The element reference is now stale.");
		}
	}

//	@AfterTest
	public void terminate() {
		w.quit();
	}

}
