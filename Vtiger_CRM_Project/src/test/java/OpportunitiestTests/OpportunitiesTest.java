package OpportunitiestTests;

import java.util.Set;



import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base_Utility.BaseClass1;

@Listeners(listeners_utility.List_Imp.class)

public class OpportunitiesTest extends BaseClass1 {
	
    @Test(priority=1, groups = {"smoke"})
	    public void createOpportunities() throws InterruptedException {
		 
		    // Open Opportunities module

	        driver1.findElement(By.xpath("//a[@href='index.php?module=Potentials&action=index' and text()='Opportunities']"))
	                .click();

	        driver1.findElement(By.xpath("//img[@title='Create Opportunity...']"))
	                .click();
	        
	        WebElement opportunityname = driver1.findElement(By.xpath("//input[@name='potentialname']"));
	        opportunityname.sendKeys("Test Opportunity");
	        
	        WebElement relatedto= driver1.findElement(By.xpath("//select[@name='related_to_type']"));
	        Select sel=new Select(relatedto);
	  
	       sel.selectByValue("Accounts");
	       
	       String parentWindow = driver1.getWindowHandle();
			
			driver1.findElement(By.cssSelector("img[title='Select']")).click();
			
			Set<String> allWindows = driver1.getWindowHandles();

			for (String window : allWindows) {
			    if (!window.equals(parentWindow)) {
			    	driver1.switchTo().window(window);
			        break;
			    }
			}
			
			driver1.findElement(By.linkText("UpdatedTest1")).click();
			
			driver1.switchTo().window(parentWindow);
			
			driver1.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
			
			
	        System.out.println(driver1.getCurrentUrl());
	        Reporter.log("Opportunities created successfully");

	        Thread.sleep(3000);
	    }
	 
    @Test(priority=2, groups = {"sanity"})
		public void modifyOpportunities() throws InterruptedException {

		    // Open Opportunities module

		 driver1.findElement(By.xpath("//a[@href='index.php?module=Potentials&action=index' and text()='Opportunities']"))
         .click();

		    // Click edit of latest/second row
	        driver1.findElement(
	                By.xpath("(//a[contains(@href,'EditView')])[2]"))
	                .click();
	        WebElement opportunityname = driver1.findElement(By.xpath("//input[@name='potentialname']"));
	        opportunityname.clear();
	        opportunityname.sendKeys("Updated Test Opportunity");

	      
		  
	        WebElement relatedto= driver1.findElement(By.xpath("//select[@name='related_to_type']"));
	        Select sel=new Select(relatedto);
	  
	       sel.selectByValue("Contacts");
	       
	       String parentWindow = driver1.getWindowHandle();
			
			driver1.findElement(By.cssSelector("img[title='Select']")).click();
			
			Set<String> allWindows = driver1.getWindowHandles();

			for (String window : allWindows) {
			    if (!window.equals(parentWindow)) {
			    	driver1.switchTo().window(window);
			        break;
			    }
			}
			
			driver1.findElement(By.linkText("Test1 Test1")).click();
			
			driver1.switchTo().window(parentWindow);
			
			driver1.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
			
			
	        System.out.println(driver1.getCurrentUrl());
	        Reporter.log("Opportunities edit successfully");

	        Thread.sleep(3000);

		}
	 
    @Test(priority=3, groups = {"regression"})
	 public void deleteOpportunities() throws InterruptedException {
	 	
	 	// Open Opportunities module
		 driver1.findElement(By.xpath("//a[@href='index.php?module=Potentials&action=index' and text()='Opportunities']"))
         .click();
	  
	 // Click delete of second row
	  driver1.findElement(
	          By.xpath("(//a[text()='del'])[2]"))
	          .click();

	  
	  Alert alert = driver1.switchTo().alert();
	  alert.accept();
      Reporter.log("Opportunities deleted successfully");

	  Thread.sleep(3000);   
	  }
	 

}
