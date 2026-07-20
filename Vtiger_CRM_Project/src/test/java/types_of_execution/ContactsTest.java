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
public class ContactsTest extends BaseClass1 {

    @Test(priority = 1, groups = {"smoke"})
    public void createContacts() throws InterruptedException {

        // Your code
    }

    @Test(priority = 2, groups = {"sanity"})
    public void modifyContacts() throws InterruptedException {

        // Your code
    }

    @Test(priority = 3, groups = {"regression"})
    public void deleteContacts() throws InterruptedException {

        // Your code
    }
}