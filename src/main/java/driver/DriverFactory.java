package driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import utils.ConfigReader;

import java.net.URL;

public class DriverFactory {

    public static WebDriver createDriver() throws Exception{
        String browser = ConfigReader.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));

        if(browser.equalsIgnoreCase("grid")){
            String gridUrl = ConfigReader.get("gridUrl");
            ChromeOptions options = new ChromeOptions();
            options.setHeadless(headless);
            return new RemoteWebDriver(new URL(gridUrl), options);
        }

        switch (browser.toLowerCase()){
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if(headless) chromeOptions.setHeadless(true);
                return new ChromeDriver(chromeOptions);
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fxOptions = new FirefoxOptions();
                if(headless) fxOptions.setHeadless(true);
                return new FirefoxDriver(fxOptions);
            default:
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver();
        }
    }
}
