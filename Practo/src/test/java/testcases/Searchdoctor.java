package testcases;

import java.awt.Window;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.Homepage;
import utility.Baseclass;

@SuppressWarnings("unused")

public class Searchdoctor extends Baseclass {
	WebDriver driver;

	@BeforeTest
	void main3()
	{
		Baseclass c= new Baseclass();
	
	}

	

	@Test
	void main2()
	{

		
		Homepage page = new Homepage(driver);
		page.tear();
		page.click();
		page.click1();
		page.sendkey();
		page.click2();
		page.click3();
	}

//	@AfterClass
//	void main3()
//	{
//		String parentwindow=driver.getWindowHandle();
//		Set<String> childwindows=driver.getWindowHandles();
//		for(String b:childwindows)
//		{
//			if(parentwindow==b)
//			{
//				driver.switchTo().window(parentwindow);
//			}
//		}
//		
//		driver.close();
//
//	}


}















