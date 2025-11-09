package SeleniumStart;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MobileShop 
{
	WebDriver w;
	
	public void initialize()
	{
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--incognito");
		w =  new ChromeDriver(op);
		w.manage().window().maximize();
		w.manage().deleteAllCookies();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	// create list of all mobile select mobile of user choice and print price of mobile and do checkout journey 
	// list 
	// list identify karo --> print price
	// click karo n checkout 
	public void checkout() throws Exception
	{
		System.out.println("which product yoy want?");
		Scanner sc = new Scanner(System.in);
		String myproduct =sc.next(); 
		w.get("https://vinothqaacademy.com/ecommerce-demo/home.html");
		List<WebElement> list = w.findElements(By.xpath("//h3"));
		for(WebElement temp :list)
		{
			String name = temp.getText();
			System.out.println(name);
			
			if(name.contains(myproduct))
			{	
				temp.click();
				Thread.sleep(2000);
				String price =w.findElement(By.xpath("//p[2]")).getText();
				System.out.println(price);
				break;
			}
			
		}// for
		
		
		
		
		
		
		
		
	}
	
	
	
	public static void main(String[] args) throws Exception 
	{
		MobileShop m =new MobileShop();
		m.initialize();
		m.checkout();

	}

}
