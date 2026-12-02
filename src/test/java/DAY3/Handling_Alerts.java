package DAY3;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;


public class Handling_Alerts {

	public static void main(String[] args) throws Exception {
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Simple Alert
		driver.findElement(By.id("alertBtn")).click();
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
	   Alert myalert =driver.switchTo().alert();
	   myalert.accept();
	
		
		//confirm Alert
		driver.findElement(By.id("confirmBtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(3000);
		//driver.switchTo().alert().accept();
		
		//dismiss the alert
		driver.switchTo().alert().dismiss();
		
		//prompt Alerts
		
	    driver.findElement(By.id("promptBtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(3000);
		String input = "Upendra QA Engineer";
		driver.switchTo().alert().sendKeys(input);
		System.out.println(input);
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		
		
		//driver.close();

	}

}
