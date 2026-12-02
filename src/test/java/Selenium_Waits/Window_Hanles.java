package Selenium_Waits;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Window_Hanles {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.findElement(By.className("whTextBox")).sendKeys("Upendra Sivajamapala");
		driver.findElement(By.id("newWindowBtn")).click();
		//System.out.println(driver.getWindowHandles());
		
		Set<String> windowIDS = driver.getWindowHandles();
		List<String> UniqID = new ArrayList(windowIDS);
		
		String ParentWindow = UniqID.get(0);
		String ChildWindow = UniqID.get(1);
		System.out.println(ParentWindow +"   " +ChildWindow);
		driver.switchTo().window(ChildWindow);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("firstName")).sendKeys("Jeethendra");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		WebElement TextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("spanishchbx")));
		driver.findElement(By.id("spanishchbx")).click();
	
		driver.close();
		
		
		
		
		
		
		
		
		

	
	
	
	}

}
