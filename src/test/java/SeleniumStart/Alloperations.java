package SeleniumStart;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class Alloperations 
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
	
	public void alertExample()
	{
		int n =5;
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		w.findElement(By.xpath("//input[@placeholder='Enter Your Name']")).sendKeys("ashish");
		w.findElement(By.cssSelector("#confirmbtn")).click();
		Alert a = w.switchTo().alert();
		String textpopup = a.getText(); 
		System.out.println(textpopup);
		//a.accept() ; // ok, yes, accept ,approve	
		a.dismiss();  // no, deny ,disapprove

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

	public void selectEx()
	{
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement ele=     w.findElement(By.xpath("//select"));
		Select s = new Select(ele);
		s.selectByIndex(2);
		s.selectByVisibleText("Option3");
		s.selectByValue("option1");	
	}
	
	public void ActionExample() throws Exception
	{
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement ele = w.findElement(By.xpath("//button[@id ='mousehover']"));
		Actions ac = new Actions(w);
		ac.moveToElement(ele).build().perform();
		
		WebElement top =  w.findElement(By.xpath("//a[@href='#top']"));
		ac.moveToElement(top).click().build().perform();
		Thread.sleep(3000);
		
		String currentUrl = w.getCurrentUrl();
		System.out.println(currentUrl);
		
		//again hovering to button
		ac.moveToElement(ele).build().perform();
		WebElement reload = w.findElement(By.xpath("//a[contains(text() , 'Reload')]"));
		ac.moveToElement(reload).click().build().perform();
		
		currentUrl =w.getCurrentUrl();
		System.out.println(currentUrl);
		
	}
	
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

	public void fileupload()
	{
		w.get("https://demoqa.com/automation-practice-form");
		w.findElement(By.xpath("//input[@id='uploadPicture']")).sendKeys("C:\\Users\\koush\\OneDrive\\Desktop\\doc.txt");
	}
	
	public void fileuploadRobot() throws Exception
	{
		w.get("https://www.foundit.in/create_account.html");
		w.findElement(By.xpath("//div[contains(text(),'Upload Resume')]")).click();
		//w.findElement(By.cssSelector("#file-upload")).sendKeys("C:\\Users\\koush\\OneDrive\\Desktop\\doc.txt");  working fine

		 Thread.sleep(3000);
		WebElement btn= w.findElement(By.xpath("//input[@id='file-upload']"));
		Actions a = new Actions(w);
		a.moveToElement(btn).click().build().perform();
		
		// Specify the file path
        String filePath = "C:\\Users\\koush\\OneDrive\\Desktop\\doc.txt";

        // Copy the file path to the clipboard
        StringSelection selection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        Thread.sleep(3000);
        // Create Robot instance
        Robot robot = new Robot();

        // Press CTRL + V
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        Thread.sleep(3000);
        // Press ENTER
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
	
        System.out.println("file uploaded successfully");
        w.quit();
	}
	
	public void dynamicDropDown() throws Exception
	{
		w.get("https://rahulshettyacademy.com/dropdownsPractise/");
		w.findElement(By.xpath("//input[contains(@id,'autosuggest')]")).sendKeys("in");
		Thread.sleep(2000);
		
		List<WebElement> list =    w.findElements(By.xpath("//li[contains(@class,'ui-menu-item')]"));  ////li[@role='presentation']

		for(WebElement temp:list)
		{
			String countryname =temp.getText();
			if(countryname.equalsIgnoreCase("Finland"))
			{
				temp.click();
				break;
			}
			
		}
		
	}
	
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

	private void multipleWindow()
	{
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		String originalwindow = w.getWindowHandle();  //23534tdgdfhfgj
		w.findElement(By.cssSelector("#openwindow")).click();  //opentab
		Set<String> allwindow=    w.getWindowHandles();  //  {23534tdgdfhfgj  , dsgdfhgfj345643645}
		
		for(String temp :allwindow)
		{
			if(!temp.equalsIgnoreCase(originalwindow)) //  dsgdfhgfj345643645  ==23534tdgdfhfgj
			{
				w.switchTo().window(temp);
				System.out.println(w.getTitle());
			}			
		}
		w.switchTo().window(originalwindow);
		
		System.out.println(w.getTitle());
		
		
	}

	public void special()
	{
		System.out.println("enter string");
		Scanner sc = new Scanner(System.in);
		String src = sc.next(); 
		
		char a[]= src.toCharArray();
		
		for(char temp :a)
		{
			if(temp=='$' ||temp=='@' || temp =='*' ||temp=='&' || temp =='#')
			{
				System.out.println(temp);
			}
				
				
		}
		
		
	}
	
	public void screenshot() throws Exception
	{
		double d =5.6;
		int n = (int)d;
		w.get("https://vinothqaacademy.com/ecommerce-demo/home.html");
		TakesScreenshot ts = (TakesScreenshot)w;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/temp.png");
		Files.copy(src, dest);
		
	}
	
	public void frameEx(String menu)
	{
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(w.getTitle());
		WebElement frame=  w.findElement(By.cssSelector("#courses-iframe"));
		w.switchTo().frame(frame);
		
		List<WebElement>  ifremMenu = w.findElements(By.xpath("//nav[@class='main-menu']/div[2]/ul/li/a"));
		for(WebElement temp :ifremMenu)
		{
			
			String meun =temp.getText();
			System.out.println(meun);
			
			if(meun.equalsIgnoreCase(menu))//
			{
				temp.click();
				break;
			}
		}
		
		
		
	}
	
	//Print price agianst specific course
	public void table()
	{
		w.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement> courseList = w.findElements(By.xpath("//table[@id='product']/tbody/tr/td[2]"));
		
		for(WebElement temp :courseList) //{sdfsf,SDfsdfsf,rgeger}
		{
			String coursename = temp.getText();
			System.out.println(coursename);
			
			if(coursename.equalsIgnoreCase("Master Selenium Automation in simple Python Language"))
			{
				String price= temp.findElement(By.xpath("following-sibling::td")).getText();   // IV how you locate neighboring sibling 
				System.out.println(price);
				break;
			}			
		}
		
	}
	
	
	public void calender(String yeartc, String monthtc, String datetc)
	{
		w.get("https://demoqa.com/automation-practice-form");
		
		//added to scroll down
		JavascriptExecutor js = (JavascriptExecutor) w;
		js.executeScript("window.scrollBy(0,500)", "");
		
		int n =15;
		w.findElement(By.cssSelector("#dateOfBirthInput")).click();
		WebElement year = w.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
		Select s = new Select(year);
		s.selectByValue(yeartc);
		
		WebElement month = w.findElement(By.xpath("//select[@class ='react-datepicker__month-select']"));
		s= new Select(month);
		s.selectByVisibleText(monthtc);
		
							    //div[contains(text(),'5')]
		w.findElement(By.xpath("//div[contains(text(),'" +datetc+ "')]")).click();
		
	}
	
	
		
	public static void main(String[] args) throws Exception 
	{
		Alloperations o = new Alloperations();
		o.initialize();
		//o.alertExample();
		//o.selectEx();
		//o.ActionExample();
		//o.dragandDrop();
		//o.fileupload();
		//o.fileuploadRobot();
		//o.dynamicDropDown();
		//o.dynamicDropDown2();
		//o.multipleWindow();
		//o.special();
		//o.screenshot();
		//o.frameEx("Courses");
		//o.table();
		o.calender("1994","April","15");
	}

	
	
}
