package DAY2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Click_Actions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
	Thread.sleep(3000);
	WebElement MaleRadio = driver.findElement(By.id("malerb"));
	if(MaleRadio.isSelected()) {
		
		System.out.println("Yes Male Radio Btn By Default is Selected");
	}

	driver.findElement(By.id("femalerb")).click();
	Thread.sleep(3000);
	driver.findElement(By.id("frenchchbx")).click();
	WebElement ChineseCheck = driver.findElement(By.id("chinesechbx"));
	ChineseCheck.click(); // first click
	
	if(ChineseCheck.isSelected()) {
		
		System.out.println("Yes, Chinese CheckBox Already checked");
		Thread.sleep(3000);
		
		ChineseCheck.click(); //for UnCheck
	
	}
	
	
	WebElement MailBox = driver.findElement(By.name("email"));
	MailBox.sendKeys("upendra@gmail.com");
	String FieldValue = MailBox.getAttribute("value");
	System.out.println(FieldValue);
	
	driver.findElement(By.id("registerbtn")).click();
	System.out.println(driver.findElement(By.id("msg")).getText());
	Thread.sleep(5000);
	driver.findElement(By.id("clearbtn")).click();
	Thread.sleep(5000);
	driver.findElement(By.linkText("Click here to navigate to the home page")).click();
	
    driver.close();
    
	
		
	}

}
