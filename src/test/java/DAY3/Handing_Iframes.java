package DAY3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handing_Iframes {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		Thread.sleep(3000);
		driver.findElement(By.linkText("Selenium Practice")).click();
		driver.findElement(By.linkText("Frames Practice")).click();
		Thread.sleep(3000);
		driver.findElement(By.className("frmTextBox")).sendKeys("Upendra Sivajampala");
		Thread.sleep(3000);
		
		driver.switchTo().frame("frm1");//Frame1 - Actions
		WebElement CourceSelect = driver.findElement(By.id("course"));
		Select ReqCource = new Select(CourceSelect);
		ReqCource.selectByIndex(3);
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		
		driver.switchTo().frame("frm2"); //Frame2 - Actions
		driver.findElement(By.id("firstName")).sendKeys("Jeethendra");
		driver.findElement(By.id("spanishchbx")).click();
		driver.findElement(By.id("email")).sendKeys("Jeethendra@123$");
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		driver.switchTo().frame("frm1");//Frame1 -second-time actions
		ReqCource.selectByValue("js");
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		
		// Switch to frm3
		driver.switchTo().frame("frm3");

		// Find the frm2 iframe inside the current frame
		WebElement frame2 = driver.findElement(By.id("frm2"));

		// Switch into frm2
		driver.switchTo().frame(frame2);

		// Now interact with elements inside frm2
		
		driver.findElement(By.id("femalerb")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("hindichbx")).click();
		driver.switchTo().defaultContent();
		driver.close();
		
		

	}

}
