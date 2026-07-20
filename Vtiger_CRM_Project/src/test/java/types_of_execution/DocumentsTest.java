package types_of_execution;

import org.openqa.selenium.Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;



import Base_Utility.BaseClass1;

@Listeners(listeners_utility.List_Imp.class)
public class DocumentsTest extends BaseClass1 {
	
    @Test(priority=1, groups = {"smoke"})
	    public void createDocuments() throws InterruptedException {

	        driver1.findElement(By.xpath("//a[@href='index.php?module=Documents&action=index' and text()='Documents']"))
	                .click();

	        driver1.findElement(By.xpath("//img[@title='Create Document...']"))
	                .click();

	        WebElement title = driver1.findElement(By.xpath("//input[@name='notes_title']"));

	        title.sendKeys("Document One");
	        
	        WebElement salutation= driver1.findElement(By.xpath("//select[@name='filelocationtype']"));
	        Select sel=new Select(salutation);
	        
	        sel.selectByValue("E");

	        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	        Reporter.log("Documents created successfully");

	        Thread.sleep(3000);
	    }
	 
	    @Test(priority=2, groups = {"sanity"})
		public void modifyDocuments() throws InterruptedException {

		    // Open Documents module
		 driver1.findElement(By.xpath("//a[@href='index.php?module=Documents&action=index' and text()='Documents']"))
         .click();

		    // Click edit of latest/second row
	        driver1.findElement(
	                By.xpath("(//a[contains(@href,'EditView')])[2]"))
	                .click();
	        
	        WebElement title = driver1.findElement(By.xpath("//input[@name='notes_title']"));
	        title.clear();
	        title.sendKeys("Updated Document One");

		  
	        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	        Reporter.log("Documents edit successfully");

	        Thread.sleep(3000);

		}
	 
	    @Test(priority=3, groups = {"regression"})
	    public void deleteOrganization() throws InterruptedException {
	    	
		 // Open Documents module
		 driver1.findElement(By.xpath("//a[@href='index.php?module=Documents&action=index' and text()='Documents']"))
         .click();

		 // Click delete of second row
	        driver1.findElement(
	                By.xpath("(//a[text()='del'])[2]"))
	                .click();
		    
	        Alert alert = driver1.switchTo().alert();
	        alert.accept();
	        Reporter.log("Documents deleted successfully");

	        Thread.sleep(3000);    
	        
	 }


}
