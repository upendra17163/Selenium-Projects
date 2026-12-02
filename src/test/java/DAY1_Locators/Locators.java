package DAY1_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	WebDriver driver = new ChromeDriver();
	driver.get("https://www.chatgpt.com/");
	driver.manage().window().maximize();
	Thread.sleep(5000);
	//driver.manage().window().minimize();
	
	//driver.manage().window().fullscreen();
	
	driver.findElement(By.id("mobile-composer-prompt")).sendKeys("selenium");
	
	
	
	
	
	
	
	
	
	
		
		
		
		
		
		
		
		
		
	}

}
