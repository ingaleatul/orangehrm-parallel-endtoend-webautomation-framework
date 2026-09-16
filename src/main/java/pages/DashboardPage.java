package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {
    private WebDriver driver = DriverManager.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");

    private By adminLink = By.xpath("//a[contains(@href, 'admin/viewAdminModule')]");
    private By pimLink = By.xpath("//a[contains(@href, 'pim/viewPimModule')]");
    private By leaveLink = By.xpath("//a[contains(@href, 'leave/viewLeaveModule')]");
    private By buzzLink = By.xpath("//a[contains(@href, 'buzz/viewBuzz')]");
    private By userMenu = By.cssSelector(".oxd-userdropdown-name");
    private By logoutLink = By.xpath("//a[text()='Logout']");

    public boolean isDisplayed(){
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void navigateToAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminLink)).click();
    }

    public void navigateToPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimLink)).click();
    }

    public void navigateToLeave() {
        wait.until(ExpectedConditions.elementToBeClickable(leaveLink)).click();
    }

    public void navigateToBuzz() {
        wait.until(ExpectedConditions.elementToBeClickable(buzzLink)).click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(userMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }
}
