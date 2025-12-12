package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver = DriverManager.getDriver();
    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");

    public boolean isDisplayed(){
        return !driver.findElements(dashboardHeader).isEmpty();
    }
}
