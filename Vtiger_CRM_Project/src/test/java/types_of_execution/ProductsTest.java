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
public class ProductsTest extends BaseClass1 {
	
    @Test(priority=1, groups = {"smoke"})
	    public void createProducts() throws InterruptedException {
		    // Open Products module

	        driver1.findElement(By.xpath("//a[@href='index.php?module=Products&action=index' and text()='Products']"))
	                .click();

	        driver1.findElement(By.xpath("//img[@title='Create Product...']"))
	                .click();
	        
	        WebElement productname = driver1.findElement(By.xpath("//input[@name='productname']"));
	        productname.sendKeys("Test Product");
	  
	       
	        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

	        System.out.println(driver1.getCurrentUrl());
	        Reporter.log("Products created successfully");

	        Thread.sleep(3000);
	    }
	 
	 
    @Test(priority=2, groups = {"sanity"})
		public void modifyProducts() throws InterruptedException {

		// Open Products module

	        driver1.findElement(By.xpath("//a[@href='index.php?module=Products&action=index' and text()='Products']"))
	                .click();

		    // Click edit of latest/second row
	        driver1.findElement(
	                By.xpath("(//a[contains(@href,'EditView')])[2]"))
	                .click();
	        WebElement productname = driver1.findElement(By.xpath("//input[@name='productname']"));
	        productname.clear();

	        productname.sendKeys("Updated Test Product");
		  
	        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	        Reporter.log("Products edit successfully");

	        Thread.sleep(3000);

		}
    @Test(priority=3, groups = {"regression"})
	 public void deleteProducts() throws InterruptedException {
	 	
	 	// Open Products module
	        driver1.findElement(By.xpath("//a[@href='index.php?module=Products&action=index' and text()='Products']"))
	 	         .click();
	  
	 // Click delete of second row
	  driver1.findElement(
	          By.xpath("(//a[text()='del'])[2]"))
	          .click();

	  
	  Alert alert = driver1.switchTo().alert();
	  alert.accept();
      Reporter.log("Products deleted successfully");

	  Thread.sleep(3000);   
	  }
}
