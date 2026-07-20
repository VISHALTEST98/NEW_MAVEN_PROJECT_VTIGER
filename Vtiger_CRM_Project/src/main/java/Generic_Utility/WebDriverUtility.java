package Generic_Utility;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class WebDriverUtility {

    // Don't Repeat Yourself
    WebDriver driver;

    public WebDriverUtility(WebDriver driver) {
        this.driver = driver;
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    /**
     * Moves the mouse to the specified element.
     *
     * @param element WebElement to hover over
     */
    public void hover(WebElement element) {
        Actions act = new Actions(driver);
        act.moveToElement(element).perform();
    }

    public void switchToWindow(String partialUrl) {

        // Get all window handles
        Set<String> windowHandles = driver.getWindowHandles();

        // Switch to the window whose URL contains the partial URL
        for (String handle : windowHandles) {
            driver.switchTo().window(handle);
            if (driver.getCurrentUrl().contains(partialUrl)) {
                break;
            }
        }
    }

    public void getBackHome() {
        // Implement if needed
    }
}