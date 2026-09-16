package pages;

import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LeavePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By leaveHeader = By.xpath("//h6[text()='Leave']");
    private final By applyLeaveTab = By.xpath("//a[text()='Apply']");
    private final By loadingSpinner = By.cssSelector(".oxd-loading-spinner");

    public LeavePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isLeavePageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(leaveHeader)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openApplyLeave() {
        wait.until(ExpectedConditions.elementToBeClickable(applyLeaveTab)).click();
        waitForPageLoad();
    }

    public void waitForPageLoad() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingSpinner));
        } catch (TimeoutException ignored) {
        }
    }
}
