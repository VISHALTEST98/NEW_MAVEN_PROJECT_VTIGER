package TroubleTicketsTests;

import org.openqa.selenium.Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base_Utility.BaseClass1;

@Listeners(listeners_utility.List_Imp.class)
public class TroubleTicketsTests extends BaseClass1{

    @Test(priority=1, groups = {"smoke"})
	    public void createTroubleTickets() throws InterruptedException {

	        driver1.findElement(By.xpath("//a[@href='index.php?module=HelpDesk&action=index' and text()='Trouble Tickets']"))
	                .click();

	        driver1.findElement(By.xpath("//img[@title='Create Ticket...']"))
	                .click();

	        WebElement title = driver1.findElement(By.xpath("//textarea[@name='ticket_title']"));

	        title.sendKeys("Tickets One");
	        
	        
	        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	        Reporter.log("Tickets created successfully");

	        Thread.sleep(3000);
	    }
	 
    @Test(priority=2, groups = {"sanity"})
	    public void modifyTroubleTickets() throws InterruptedException {

	        driver1.findElement(By.xpath("//a[@href='index.php?module=HelpDesk&action=index' and text()='Trouble Tickets']"))
	                .click();
	        
	     // Click edit of latest/second row
	        driver1.findElement(
	                By.xpath("(//a[contains(@href,'EditView')])[2]"))
	                .click();
	        
	        WebElement title = driver1.findElement(By.xpath("//textarea[@name='ticket_title']"));
title.clear();
	        title.sendKeys("Updated Tickets One");
	        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

	        Reporter.log("Tickets Edited successfully");

	        Thread.sleep(3000);
	    }
	 
	 
    @Test(priority=3, groups = {"regression"})
	    public void deleteTroubleTickets() throws InterruptedException {
	    	
		 driver1.findElement(By.xpath("//a[@href='index.php?module=HelpDesk&action=index' and text()='Trouble Tickets']"))
         .click();

		 // Click delete of second row
	        driver1.findElement(
	                By.xpath("(//a[text()='del'])[2]"))
	                .click();
		    
	        Alert alert = driver1.switchTo().alert();
	        alert.accept();
	        Reporter.log("Tickets deleted successfully");

	        Thread.sleep(3000);    
	        
	 }
}
