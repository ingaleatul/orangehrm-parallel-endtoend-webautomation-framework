package tests;

import base.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BuzzPage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

public class BuzzTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void loginAndNavigateToBuzz() {
        new LoginPage().login(
            ConfigReader.get("defaultUsername", "Admin"),
            ConfigReader.get("defaultPassword", "admin123")
        );
        new DashboardPage().navigateToBuzz();
    }

    @Test(priority = 1, description = "TC27 - Buzz module loads with correct header")
    public void verifyBuzzPageDisplayed() {
        BuzzPage buzz = new BuzzPage();
        Assert.assertTrue(buzz.isBuzzPageDisplayed(),
            "Buzz page header should be displayed");
    }

    @Test(priority = 2, description = "TC28 - Buzz post input box is visible")
    public void verifyPostInputVisible() {
        BuzzPage buzz = new BuzzPage();
        Assert.assertTrue(buzz.isPostInputDisplayed(),
            "Post input box should be visible");
    }

    @Test(priority = 3, description = "TC29 - Verify Buzz page URL structure")
    public void verifyBuzzPageUrl() {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/buzz/viewBuzz"),
            "URL should contain /buzz/viewBuzz");
    }
}
