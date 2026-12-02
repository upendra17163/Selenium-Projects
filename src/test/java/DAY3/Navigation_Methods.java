package DAY3;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation_Methods {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.com");
	driver.findElement(By.name("q")).sendKeys("ChatGPT",Keys.ENTER);
	Thread.sleep(3000);
	driver.navigate().to("https://www.demoblaze.com/index.html");
	driver.findElement(By.id("login2")).click();
	Thread.sleep(3000);
	driver.navigate().back();
	Thread.sleep(3000);
	driver.navigate().forward();
	Thread.sleep(3000);
	driver.findElement(By.id("loginusername")).sendKeys("pavanol");
	driver.findElement(By.id("loginpassword")).sendKeys("test@123");
	Thread.sleep(3000);
	driver.navigate().refresh();
	Thread.sleep(3000);
	driver.quit();
	


	}

}
