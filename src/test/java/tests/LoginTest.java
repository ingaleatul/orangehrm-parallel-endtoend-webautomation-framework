package tests;

import base.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.CsvUtils;
import utils.ExcelUtils;
import utils.JsonUtils;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.Duration;
import java.util.List;

public class LoginTest extends BaseTest {

    // ─────────────────── TC01: Valid Login ───────────────────
    @Test(priority = 1, description = "Verify login with valid credentials")
    public void verifyValidLogin() {
        LoginPage login = new LoginPage();
        login.login("Admin", "admin123");
        DashboardPage dash = new DashboardPage();
        Assert.assertTrue(dash.isDisplayed(), "Dashboard should be visible after valid login");
    }

    // ─────────────────── TC02: Invalid Password ───────────────────
    @Test(priority = 2, description = "Verify login with invalid password shows error")
    public void verifyInvalidPassword() {
        LoginPage login = new LoginPage();
        login.login("Admin", "wrongpassword");
        Assert.assertTrue(login.isErrorMessageDisplayed(), "Error message should be displayed for invalid password");
    }

    // ─────────────────── TC03: Empty Credentials ───────────────────
    @Test(priority = 3, description = "Verify login with empty credentials shows error")
    public void verifyEmptyCredentials() {
        LoginPage login = new LoginPage();
        login.login("", "");
        Assert.assertTrue(login.isErrorMessageDisplayed(), "Error message should be displayed for empty credentials");
    }

    // ─────────────────── TC04: Empty Username ───────────────────
    @Test(priority = 4, description = "Verify login with empty username shows error")
    public void verifyEmptyUsername() {
        LoginPage login = new LoginPage();
        login.login("", "admin123");
        Assert.assertTrue(login.isErrorMessageDisplayed(), "Error message should be displayed for empty username");
    }

    // ─────────────────── TC05: Empty Password ───────────────────
    @Test(priority = 5, description = "Verify login with empty password shows error")
    public void verifyEmptyPassword() {
        LoginPage login = new LoginPage();
        login.login("Admin", "");
        Assert.assertTrue(login.isErrorMessageDisplayed(), "Error message should be displayed for empty password");
    }

    // ─────────────────── TC06: Login URL Validation ───────────────────
    @Test(priority = 6, description = "Verify login page URL is correct")
    public void verifyLoginPageUrl() {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/web/index.php/auth/login"),
                "URL should contain /web/index.php/auth/login");
    }

    // ─────────────────── TC07: Login Page Title ───────────────────
    @Test(priority = 7, description = "Verify login page title")
    public void verifyLoginPageTitle() {
        String title = DriverManager.getDriver().getTitle();
        Assert.assertTrue(title.contains("OrangeHRM"), "Page title should contain OrangeHRM");
    }

    // ─────────────────── TC08: Verify Logout ───────────────────
    @Test(priority = 8, description = "Verify user can logout successfully")
    public void verifyLogout() {
        LoginPage login = new LoginPage();
        login.login("Admin", "admin123");
        DashboardPage dash = new DashboardPage();
        dash.logout();
        Assert.assertTrue(login.isLoginButtonDisplayed(), "Should be redirected back to Login page");
    }

    // ─────────────────── TC09: CSV Data-Driven Login ───────────────────
    @Test(priority = 9, dataProvider = "csvData",
          description = "Data-driven login with CSV credentials")
    public void verifyLoginWithCSV(String username, String password) {
        LoginPage login = new LoginPage();
        login.login(username, password);
        DashboardPage dash = new DashboardPage();
        Assert.assertTrue(dash.isDisplayed(), "Dashboard should be visible for CSV data: " + username);
    }

    @DataProvider(name = "csvData")
    public Object[][] csvData() {
        List<String[]> rows = CsvUtils.readCSV("data/login-data.csv");
        int start = 1;
        Object[][] data = new Object[rows.size() - start][2];
        for (int i = start; i < rows.size(); i++) {
            data[i - start][0] = rows.get(i)[0];
            data[i - start][1] = rows.get(i)[1];
        }
        return data;
    }

    // ─────────────────── TC10: Excel Data-Driven Login ───────────────────
    @Test(priority = 10, dataProvider = "excelData",
          description = "Data-driven login with Excel credentials")
    public void verifyLoginWithExcel(String username, String password) {
        LoginPage login = new LoginPage();
        login.login(username, password);
        DashboardPage dash = new DashboardPage();
        Assert.assertTrue(dash.isDisplayed(), "Dashboard should be visible for Excel data: " + username);
    }

    @DataProvider(name = "excelData")
    public Object[][] excelData() {
        List<String[]> rows = ExcelUtils.readExcel("data/login-data.xlsx");
        int start = 1;
        Object[][] data = new Object[rows.size() - start][2];
        for (int i = start; i < rows.size(); i++) {
            data[i - start][0] = rows.get(i)[0];
            data[i - start][1] = rows.get(i)[1];
        }
        return data;
    }

    // ─────────────────── TC11: JSON Data-Driven Login ───────────────────
    @Test(priority = 11, dataProvider = "jsonData",
          description = "Data-driven login with JSON credentials")
    public void verifyLoginWithJson(String username, String password) {
        LoginPage login = new LoginPage();
        login.login(username, password);
        DashboardPage dash = new DashboardPage();
        Assert.assertTrue(dash.isDisplayed(), "Dashboard should be visible for JSON data: " + username);
    }

    @DataProvider(name = "jsonData")
    public Object[][] jsonData() {
        JsonNode root = JsonUtils.readJson("data/login-data.json");
        if (root == null || !root.isArray()) return new Object[0][];
        Object[][] data = new Object[root.size()][2];
        for (int i = 0; i < root.size(); i++) {
            JsonNode node = root.get(i);
            data[i][0] = node.get("username").asText();
            data[i][1] = node.get("password").asText();
        }
        return data;
    }
}
