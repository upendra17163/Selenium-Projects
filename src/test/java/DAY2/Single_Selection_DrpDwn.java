package DAY2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Single_Selection_DrpDwn {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
	Thread.sleep(3000);
	WebElement SingleDrpDwn = driver.findElement(By.id("course"));
	Select courceNameDrp = new Select(SingleDrpDwn);
	courceNameDrp.selectByIndex(1);
	Thread.sleep(3000);
	courceNameDrp.selectByValue("js");
	Thread.sleep(3000);
	courceNameDrp.selectByVisibleText("Dot Net");
	
	
	//print List of options
	
 List<WebElement> PrintOptions = courceNameDrp.getOptions();
     for(WebElement options : PrintOptions) {
    	 System.out.println(options.getText());
    	 
     }
		 
	//Print Selected Single Option.
     
  String selectedOption = courceNameDrp.getFirstSelectedOption().getText();
  System.out.println("FinalSelection:" + selectedOption);
  
  
  driver.close();
  
  
	
	
	
	
	
	
	
		
		
	}

}
