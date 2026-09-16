package tests;

import base.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.PIMPage;
import utils.ConfigReader;

public class PIMTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void loginAndNavigateToPIM() {
        new LoginPage().login(
            ConfigReader.get("defaultUsername", "Admin"),
            ConfigReader.get("defaultPassword", "admin123")
        );
        new DashboardPage().navigateToPIM();
    }

    @Test(priority = 1, description = "TC19 - PIM module loads with correct header")
    public void verifyPIMPageDisplayed() {
        PIMPage pim = new PIMPage();
        Assert.assertTrue(pim.isPIMPageDisplayed(),
            "PIM page header should be displayed");
    }

    @Test(priority = 2, description = "TC20 - Add Employee button is visible")
    public void verifyAddEmployeeButtonVisible() {
        PIMPage pim = new PIMPage();
        Assert.assertTrue(pim.isAddEmployeeButtonDisplayed(),
            "Add Employee button should be displayed in PIM module");
    }

    @Test(priority = 3, description = "TC21 - Employee list table shows records")
    public void verifyEmployeeTableHasRecords() {
        PIMPage pim = new PIMPage();
        pim.openEmployeeListMenu();
        int rowCount = pim.getEmployeeTableRowCount();
        Assert.assertTrue(rowCount > 0,
            "Employee table should contain at least one record");
    }

    @Test(priority = 4, description = "TC22 - Verify PIM page URL structure")
    public void verifyPIMPageUrl() {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/pim/viewEmployeeList"),
            "URL should contain /pim/viewEmployeeList");
    }

    @Test(priority = 5, description = "TC23 - Click Add Employee navigates correctly")
    public void verifyClickAddEmployeeNavigates() {
        PIMPage pim = new PIMPage();
        pim.clickAddEmployee();
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("addEmployee"),
            "URL should contain addEmployee");
    }
}
