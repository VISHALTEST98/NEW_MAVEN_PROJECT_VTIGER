package types_of_execution;

import org.openqa.selenium.Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base_Utility.BaseClass1;

@Listeners(listeners_utility.List_Imp.class)
public class OrganizationTest extends BaseClass1 {

    @Test(priority=1, groups = {"smoke"})
    public void createOrganization() throws InterruptedException {

        driver1.findElement(By.xpath("//a[@href='index.php?module=Accounts&action=index' and text()='Organizations']"))
                .click();

        driver1.findElement(By.xpath("//img[@title='Create Organization...']"))
                .click();

        WebElement organizename = driver1.findElement(By.xpath("//input[@name='accountname']"));

        organizename.sendKeys("Test1");

        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
        Reporter.log("Organization created successfully");

        Thread.sleep(3000);
    }

    @Test(priority=2, groups = {"sanity"})
    		public void modifyOrganization() throws InterruptedException {

    		    // Open Organizations module
    		    driver1.findElement(
    		            By.xpath("//a[@href='index.php?module=Accounts&action=index' and text()='Organizations']"))
    		            .click();

    		    // Click edit of latest/second row
    	        driver1.findElement(
    	                By.xpath("(//a[contains(@href,'EditView')])[2]"))
    	                .click();
    	        
    	        WebElement organizename = driver1.findElement(By.xpath("//input[@name='accountname']"));
    	        organizename.clear();
    	        organizename.sendKeys("UpdatedTest1");

    		  
    	        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
    	        Reporter.log("Organization edit successfully");

    	        Thread.sleep(3000);
 
    		}

    	

    	    @Test(priority=3, groups = {"regression"})
    public void deleteOrganization() throws InterruptedException {
    	
    	 // Open Organizations module
	    driver1.findElement(
	            By.xpath("//a[@href='index.php?module=Accounts&action=index' and text()='Organizations']"))
	            .click();
	    
	 // Click delete of second row
        driver1.findElement(
                By.xpath("(//a[text()='del'])[2]"))
                .click();

	    
        Alert alert = driver1.switchTo().alert();
        alert.accept();
        Reporter.log("Organization deleted successfully");

        Thread.sleep(3000);    }
}

