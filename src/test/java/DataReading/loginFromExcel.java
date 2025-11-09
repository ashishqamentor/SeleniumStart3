package DataReading;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class loginFromExcel
{
	WebDriver w;
	
	@BeforeTest
	public void initaize()
	{
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--incognito");
		w = new ChromeDriver(op);
		w.manage().deleteAllCookies();
		w.manage().window().maximize();
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	

	@Test
	public void login() throws Exception
	{
		FileInputStream fis = new FileInputStream("./Data/login.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh    = wb.getSheetAt(0);
		
		int lastrow = sh.getLastRowNum();
		
		for(int i=0;i<lastrow;i++)
		{
			XSSFRow row	 = sh.getRow(i+1);
			XSSFCell Username_cell = row.getCell(0);
			XSSFCell password_cell = row.getCell(1);
			
			String username = Username_cell.getStringCellValue();
			String password = password_cell.getStringCellValue();
			
			w.get("https://www.saucedemo.com/");
			w.findElement(By.cssSelector("#user-name")).sendKeys(username);
			w.findElement(By.cssSelector("#password")).sendKeys(password);
			w.findElement(By.cssSelector("#login-button")).click();
			
			String currneturl = w.getCurrentUrl();
			
			
			//print result
			XSSFCell resultcell =row.createCell(2);
			if(currneturl.contains("inventory"))
			{
				System.out.println("pass");
				resultcell.setCellValue("pass");
				
			}
			else
			{
				System.out.println("fail");
				resultcell.setCellValue("fail");
			}
			
			FileOutputStream fos = new FileOutputStream("./Data/login.xlsx");
			wb.write(fos);
			
		}//for
		wb.close();
}
	@AfterTest
	public void terminate()
	{
		w.quit();
	}
	
	
	
	
}
