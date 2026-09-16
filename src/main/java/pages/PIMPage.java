package pages;

import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for OrangeHRM PIM Module.
 */
public class PIMPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pimHeader = By.xpath("//h6[text()='PIM']");
    private final By employeeListTab = By.xpath("//span[text()='Employee List']/parent::a");
    private final By addEmployeeButton = By.xpath("//button[contains(@class,'oxd-button--secondary')]");
    private final By employeeTableRows = By.cssSelector(".oxd-table-body .oxd-table-row");
    private final By loadingSpinner = By.cssSelector(".oxd-loading-spinner");

    public PIMPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isPIMPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(pimHeader)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openEmployeeListMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(employeeListTab)).click();
        waitForPageLoad();
    }

    public void clickAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeButton)).click();
    }

    public void waitForPageLoad() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingSpinner));
        } catch (TimeoutException ignored) {
        }
    }

    public int getEmployeeTableRowCount() {
        waitForPageLoad();
        return driver.findElements(employeeTableRows).size();
    }

    public boolean isAddEmployeeButtonDisplayed() {
        try {
            return driver.findElement(addEmployeeButton).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}