package SeleniumStart;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class launch
{
	// gobal / class level
 	 static WebDriver w;  //declare 
 	 public	static int n ;
	
	public static void intialize()     // if method static --> variable must br static									
									// if method is non-static --> varible can be or cannot be static 
	{	 
		//local variable
		System.out.println("enter browser name ");
		Scanner sc = new Scanner(System.in);
		String browser = sc.next();
		if(browser.contains("chrome"))
		{
			ChromeOptions op = new ChromeOptions();
			op.addArguments("--incognito");
			if(browser.contains("headless"))
			{
				op.addArguments("headless");
			}

			w = new ChromeDriver(op);
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			EdgeOptions op = new EdgeOptions();
			op.addArguments("inprivate");
			w = new EdgeDriver(op);
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			FirefoxOptions op = new FirefoxOptions();
			op.addArguments("-private");
			w= new FirefoxDriver(op);
		}
		
		w.manage().window().maximize();
		w.manage().deleteAllCookies();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	public static void main(String[] args) throws Exception 
	{
		launch l = new launch();
		l.intialize();
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		String title = w.getTitle();
		System.out.println("title of page is -->"+title);

		String currnetUrl = w.getCurrentUrl();
		Thread.sleep(3000);
		System.out.println("currentURL of page is --> "+currnetUrl);
		
		w.close(); // current working browser
		w.quit(); // terminate all open browser instance 
	}
	
}
