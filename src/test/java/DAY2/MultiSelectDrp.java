package DAY2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDrp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
	Thread.sleep(3000);
	
	WebElement MLTDrop = driver.findElement(By.id("ide"));
	Select ReqOption = new Select(MLTDrop);
	
	ReqOption.selectByValue("nb");
	Thread.sleep(3000);
	ReqOption.selectByVisibleText("IntelliJ IDEA");
	Thread.sleep(3000);
	ReqOption.selectByIndex(0);
	
	Thread.sleep(3000);
	
	ReqOption.deselectByValue("ij");
	
	//System.out.println(MLTDrop.getText());
	
	
	List<WebElement> Selecting_ALL_Options =  ReqOption.getOptions();
	for(WebElement WantedOptions:Selecting_ALL_Options) {
		
		System.out.println(WantedOptions.getText()); 
	}
	
	
	
	driver.close();
	
	

	
	}

}
