package pages;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	WebDriver driver;
	
	public Homepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
//	@FindBy(xpath="//*[contains(text(),\"Careers\")]")
//	public WebElement f;
//	
//	public void searchclick()
//	{
//	    f.click();
//	}
	
	@FindBy(xpath="//input[@data-qa-id='omni-searchbox-locality']")
	public WebElement g;
	
	public void click()
	{
		g.click();
	}
	
	@FindBy(xpath="//span[@class='c-omni-clear']")
	public WebElement f;
	
	public void click1()
	{
		f.click();
	}
	
	@FindBy(xpath="//input[@data-qa-id='omni-searchbox-locality']")
	public WebElement h;
	public void sendkey()
	{
		h.sendKeys("Ambattur");
	}
	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(100));
	
	@FindBy(xpath="//div[contains(text(),'Ambattur')]")
	public WebElement u;
	
	public void click2()
	{
		u.click();
	}
	@FindBy(xpath="//div[contains(text(),'Dentist')]")
	public WebElement s;
	public void click3()
	{
		s.click();
	}
	
	
	public void tear()
	{

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	FluentWait<WebDriver> w= new FluentWait<WebDriver>(driver);
	w.withTimeout(Duration.ofSeconds(30));
	w.pollingEvery(Duration.ofSeconds(40));
	w.ignoring(NoSuchElementException.class);
	w.until(ExpectedConditions.visibilityOfElementLocated(By.id("")));
	driver.get("https://www.practo.com");
	driver.manage().window().maximize();
	}
	

}

