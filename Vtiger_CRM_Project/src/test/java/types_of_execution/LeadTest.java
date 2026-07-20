package types_of_execution;

import org.openqa.selenium.Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base_Utility.BaseClass1;

@Listeners(listeners_utility.List_Imp.class)
public class LeadTest extends BaseClass1 {

    @Test(priority=1, groups = {"smoke"})
    public void createLead() throws InterruptedException {

        driver1.findElement(By.xpath("//a[text()='Leads']"))
                .click();

        driver1.findElement(By.xpath("//img[@title='Create Lead...']"))
                .click();

        WebElement lastname = driver1.findElement(By.xpath("//input[@name='lastname']"));
        lastname.sendKeys("Test1");

        WebElement company = driver1.findElement(By.xpath("//input[@name='company']"));
        company.sendKeys("TestCompany");

        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        System.out.println(driver1.getCurrentUrl());
        Reporter.log("Leads created successfully");

        Thread.sleep(3000);
    }

    @Test(priority=2, groups = {"sanity"})
    public void modifyLead() throws InterruptedException {

        driver1.findElement(By.xpath("//a[text()='Leads']"))
                .click();

        // Click edit of latest/second row
        driver1.findElement(
                By.xpath("(//a[contains(@href,'EditView')])[2]"))
                .click();

        WebElement lastname = driver1.findElement(By.xpath("//input[@name='lastname']"));
        lastname.clear();
        lastname.sendKeys("UpdatedTest");

        WebElement company = driver1.findElement(By.xpath("//input[@name='company']"));
        company.clear();
        company.sendKeys("UpdatedCompany");

        driver1.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
        Reporter.log("Leads Edit successfully");

        Thread.sleep(3000);
    }

    @Test(priority=3, groups = {"regression"})
    public void deleteLead() throws InterruptedException {

        driver1.findElement(By.xpath("//a[text()='Leads']"))
                .click();

        // Click delete of second row
        driver1.findElement(
                By.xpath("(//a[text()='del'])[2]"))
                .click();

        Alert alert = driver1.switchTo().alert();
        alert.accept();
        Reporter.log("Leads deleted successfully");

        Thread.sleep(3000);
    }
}