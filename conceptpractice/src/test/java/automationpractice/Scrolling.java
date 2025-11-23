package automationpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(automationpractice.Listener.class)
public class Scrolling {
    
	    @Test
	    public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		JavascriptExecutor sc= (JavascriptExecutor)driver;
		//sc.executeScript("window.scrollBy(0,1500)", "");
		WebElement w=driver.findElement(By.xpath("//p[text()='Green Side Placket Detail T-Shirt']"));
		sc.executeScript("arguments[0].scrollIntoView();", w);
		Assert.assertEquals("True", "False");
		
		
		}

}
