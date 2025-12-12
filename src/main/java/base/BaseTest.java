package base;

import driver.DriverFactory;
import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

public class BaseTest {

    @BeforeMethod
    public void setUp() throws Exception{
        WebDriver driver = DriverFactory.createDriver();
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
        int implicit = Integer.parseInt(ConfigReader.get("implicitWait"));
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(implicit));
        driver.get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod
    public void tearDown(){
        try{
            DriverManager.getDriver().quit();
        }catch (Exception ignored){ }
        DriverManager.unload();
    }
}
