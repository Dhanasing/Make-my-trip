package utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	
	WebDriver driver;
	
	@Parameters("Browser")
	public void main1(String Brows) throws InterruptedException, IOException {

		//		FileInputStream i= new FileInputStream("config.properties");
		//		Properties p = new Properties();
		//		p.load(i);
		//		String launchbrowser=p.getProperty("Browser");

		if(Brows.equalsIgnoreCase("Chrome"))
		{

			driver= new ChromeDriver();
			WebDriverManager.chromedriver().setup();


		}

		else if(Brows.equalsIgnoreCase("firefox"))
		{
			driver= new FirefoxDriver();			
			WebDriverManager.firefoxdriver().setup();
		}
		else if(Brows.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
			WebDriverManager.edgedriver().setup();
		}
		else
		{
			System.out.println("Please enter the correct browser");
		}
	}

}
