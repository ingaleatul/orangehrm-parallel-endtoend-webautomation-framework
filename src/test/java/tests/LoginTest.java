package tests;

import base.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.CsvUtils;
import utils.ExcelUtils;
import utils.JsonUtils;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "csvData")
    public void verifyLoginWithCSV(String username, String password){
        LoginPage login = new LoginPage();
        login.login(username, password);
        DashboardPage dash = new DashboardPage();
        assert dash.isDisplayed();
    }

    @DataProvider(name = "csvData")
    public Object[][] csvData() {
        List<String[]> rows = CsvUtils.readCSV("data/login-data.csv");
        // skip header if present
        int start = 1;
        Object[][] data = new Object[rows.size()-start][2];
        for(int i=start;i<rows.size();i++){
            data[i-start][0] = rows.get(i)[0];
            data[i-start][1] = rows.get(i)[1];
        }
        return data;
    }

    @Test(dataProvider = "excelData")
    public void verifyLoginWithExcel(String username, String password){
        LoginPage login = new LoginPage();
        login.login(username, password);
        DashboardPage dash = new DashboardPage();
        assert dash.isDisplayed();
    }

    @DataProvider(name = "excelData")
    public Object[][] excelData(){
        List<String[]> rows = ExcelUtils.readExcel("data/login-data.xlsx");
        int start = 1;
        Object[][] data = new Object[rows.size()-start][2];
        for(int i=start;i<rows.size();i++){
            data[i-start][0] = rows.get(i)[0];
            data[i-start][1] = rows.get(i)[1];
        }
        return data;
    }

    @Test(dataProvider = "jsonData")
    public void verifyLoginWithJson(String username, String password){
        LoginPage login = new LoginPage();
        login.login(username, password);
        DashboardPage dash = new DashboardPage();
        assert dash.isDisplayed();
    }

    @DataProvider(name = "jsonData")
    public Object[][] jsonData(){
        JsonNode root = JsonUtils.readJson("data/login-data.json");
        if(root==null || !root.isArray()) return new Object[0][];
        Object[][] data = new Object[root.size()][2];
        for(int i=0;i<root.size();i++){
            JsonNode node = root.get(i);
            data[i][0] = node.get("username").asText();
            data[i][1] = node.get("password").asText();
        }
        return data;
    }
}
