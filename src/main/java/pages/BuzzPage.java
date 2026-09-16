package pages;

import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BuzzPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By buzzHeader = By.xpath("//h6[text()='Buzz']");
    private final By postInput = By.cssSelector("textarea.oxd-buzz-post-input");
    private final By buzzFeedItems = By.cssSelector(".orangehrm-buzz-post");
    private final By loadingSpinner = By.cssSelector(".oxd-loading-spinner");

    public BuzzPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isBuzzPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(buzzHeader)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isPostInputDisplayed() {
        try {
            return driver.findElement(postInput).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public int getBuzzFeedCount() {
        waitForPageLoad();
        return driver.findElements(buzzFeedItems).size();
    }

    public void waitForPageLoad() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingSpinner));
        } catch (TimeoutException ignored) {
        }
    }
}
