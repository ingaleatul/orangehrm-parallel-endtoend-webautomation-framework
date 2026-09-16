package tests;

import base.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LeavePage;
import pages.LoginPage;
import utils.ConfigReader;

public class LeaveTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void loginAndNavigateToLeave() {
        new LoginPage().login(
            ConfigReader.get("defaultUsername", "Admin"),
            ConfigReader.get("defaultPassword", "admin123")
        );
        new DashboardPage().navigateToLeave();
    }

    @Test(priority = 1, description = "TC24 - Leave module loads with correct header")
    public void verifyLeavePageDisplayed() {
        LeavePage leave = new LeavePage();
        Assert.assertTrue(leave.isLeavePageDisplayed(),
            "Leave page header should be displayed");
    }

    @Test(priority = 2, description = "TC25 - Verify Leave page URL structure")
    public void verifyLeavePageUrl() {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/leave/viewLeaveList"),
            "URL should contain /leave/viewLeaveList");
    }

    @Test(priority = 3, description = "TC26 - Verify Apply Leave menu navigation")
    public void verifyApplyLeaveMenuNavigation() {
        LeavePage leave = new LeavePage();
        leave.openApplyLeave();
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("applyLeave"),
            "URL should contain applyLeave");
    }
}
