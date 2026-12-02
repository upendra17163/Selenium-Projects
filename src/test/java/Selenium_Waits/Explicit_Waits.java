package Selenium_Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit_Waits{

public static void main(String[]args ){
	
	/* visibilityOfElementLocated()
       elementToBeClickable()
       presenceOfElementLocated()
       alertIsPresent()
       invisibilityOfElementLocated() */
	
	
	
	
	// visibilityOfElementLocated()//
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.hyrtutorials.com/p/waits-demo.html#google_vignette");

		driver.findElement(By.id("btn1")).click();
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement TextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txt1")));
    TextBox.sendKeys("Jeethendra");
    driver.findElement(By.id("btn2")).click();
    //WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(12));
    WebElement TextBox2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txt2")));
    TextBox2.sendKeys("Upendra");
     driver.close();
	
	
    
    
		    
		
	
	
	
	
	
	
}

}




