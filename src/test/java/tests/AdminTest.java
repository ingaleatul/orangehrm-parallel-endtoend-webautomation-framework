package tests;

import base.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

public class AdminTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void loginAsAdmin() {
        new LoginPage().login(
            ConfigReader.get("defaultUsername", "Admin"),
            ConfigReader.get("defaultPassword", "admin123")
        );
        new DashboardPage().navigateToAdmin();
    }

    @Test(priority = 1, description = "TC12 - Admin module loads with correct header")
    public void verifyAdminPageDisplayed() {
        AdminPage admin = new AdminPage();
        Assert.assertTrue(admin.isAdminPageDisplayed(),
            "Admin page header should be displayed");
    }

    @Test(priority = 2, description = "TC13 - Add User button is visible")
    public void verifyAddUserButtonVisible() {
        AdminPage admin = new AdminPage();
        Assert.assertTrue(admin.isAddUserButtonDisplayed(),
            "Add User button should be displayed");
    }

    @Test(priority = 3, description = "TC14 - System users table shows records")
    public void verifySystemUsersTableHasRecords() {
        AdminPage admin = new AdminPage();
        int rowCount = admin.getUserTableRowCount();
        Assert.assertTrue(rowCount > 0,
            "System users table should contain at least one record");
    }

    @Test(priority = 4, description = "TC15 - Verify Admin page URL structure")
    public void verifyAdminPageUrl() {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/admin/viewSystemUsers"),
            "URL should contain /admin/viewSystemUsers");
    }

    @Test(priority = 5, description = "TC16 - Verify User Management navigation works")
    public void verifyUserManagementNavigation() {
        AdminPage admin = new AdminPage();
        admin.openUserManagementMenu();
        Assert.assertTrue(admin.isAdminPageDisplayed(),
            "Admin page should remain active after clicking User Management");
    }

    @Test(priority = 6, description = "TC17 - Click Add User button opens form")
    public void verifyClickAddUserNavigates() {
        AdminPage admin = new AdminPage();
        admin.clickAddUser();
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("saveSystemUser"),
            "URL should navigate to saveSystemUser page");
    }

    @Test(priority = 7, description = "TC18 - Table row count is greater than zero after refresh")
    public void verifyTableRowsAfterWait() {
        AdminPage admin = new AdminPage();
        admin.waitForPageLoad();
        Assert.assertTrue(admin.getUserTableRowCount() >= 1,
            "Table should still have at least 1 record");
    }
}
