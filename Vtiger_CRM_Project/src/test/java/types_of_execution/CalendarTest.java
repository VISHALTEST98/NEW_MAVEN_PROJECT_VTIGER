package types_of_execution;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base_Utility.BaseClass1;

@Listeners(listeners_utility.List_Imp.class)
public class CalendarTest extends BaseClass1 {

    @Test(priority=1, groups = {"smoke"})
    public void createOrganization() throws InterruptedException {

        driver1.findElement(By.xpath("//a[text()='Calendar']"))
                .click();

        driver1.findElement(By.xpath("//a[text()='All Events & Todos']"))
                .click();

        Thread.sleep(3000);
    }
}