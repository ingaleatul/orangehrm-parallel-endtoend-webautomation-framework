package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver = DriverManager.getDriver();

    private By username = By.name("username");
    private By password = By.name("password");
    private By loginBtn = By.xpath("//button[@type='submit']");

    public void enterUsername(String user){ driver.findElement(username).sendKeys(user); }
    public void enterPassword(String pass){ driver.findElement(password).sendKeys(pass); }
    public void clickLogin(){ driver.findElement(loginBtn).click(); }

    public void login(String user, String pass){
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
}
