package Base_Utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass1 {

    public WebDriver driver1;
    public static WebDriver sdriver1;

    @Parameters("browser")
    @BeforeClass
    public void openBrowser(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {
            driver1 = new ChromeDriver();
        } 
        else if (browser.equalsIgnoreCase("edge")) {
            driver1 = new EdgeDriver();
        } 
        else if (browser.equalsIgnoreCase("firefox")) {
            driver1 = new FirefoxDriver();
        } 
        else {
            throw new RuntimeException("Invalid Browser Name : " + browser);
        }

        sdriver1 = driver1;

        driver1.manage().window().maximize();
        driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @BeforeMethod
    public void loginVtiger() {

        driver1.get("http://localhost:8888/");

        driver1.findElement(By.name("user_name")).sendKeys("admin");
        driver1.findElement(By.name("user_password")).sendKeys("admin");
        driver1.findElement(By.id("submitButton")).click();
    }

    @AfterMethod
    public void logoutVtiger() {

        WebElement profile = driver1.findElement(
                By.xpath("//img[@src='themes/softed/images/user.PNG']"));

        Actions actions = new Actions(driver1);
        actions.moveToElement(profile).perform();

        driver1.findElement(By.linkText("Sign Out")).click();
    }

    @AfterClass
    public void closeBrowser() {

        if (driver1 != null) {
            driver1.quit();
        }
    }
}