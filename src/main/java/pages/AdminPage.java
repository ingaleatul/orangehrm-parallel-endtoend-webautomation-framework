package pages;

import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for OrangeHRM Admin Module.
 */
public class AdminPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By adminHeader = By.xpath("//h6[text()='Admin']");
    private final By userManagementTab = By.xpath("//span[text()='User Management']/parent::li");
    private final By addUserButton = By.xpath("//button[contains(@class,'oxd-button--secondary')]");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By userTableRows = By.cssSelector(".oxd-table-body .oxd-table-row");
    private final By loadingSpinner = By.cssSelector(".oxd-loading-spinner");

    public AdminPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isAdminPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(adminHeader)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openUserManagementMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(userManagementTab)).click();
    }

    public void clickAddUser() {
        wait.until(ExpectedConditions.elementToBeClickable(addUserButton)).click();
    }

    public void waitForPageLoad() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingSpinner));
        } catch (TimeoutException ignored) {
        }
    }

    public int getUserTableRowCount() {
        waitForPageLoad();
        return driver.findElements(userTableRows).size();
    }

    public boolean isAddUserButtonDisplayed() {
        try {
            return driver.findElement(addUserButton).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}