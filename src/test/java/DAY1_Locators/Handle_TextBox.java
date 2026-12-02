package DAY1_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Handle_TextBox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://github.com/login");
	Thread.sleep(3000);
	WebElement userText = driver.findElement(By.id("login_field"));
	if(userText.isDisplayed()) {
	if(userText.isEnabled()) {
		
		userText.sendKeys("Upendra");
		
		String enteredText = userText.getAttribute("value");
		
		System.out.println(enteredText );
		userText.clear();
	    Thread.sleep(3000);
	    userText.sendKeys("sivajmpala");
	    String entered_value = userText.getAttribute("value");
	    System.out.println(entered_value);
	    
	    Thread.sleep(3000);
	    
		
	}
		
	else
		System.err.println("User Text Box Not Enabled");
	
	
		
	}
	
	else
		System.err.println("User text box not Disabled");

	driver.close();
		
	}

	
   
}


