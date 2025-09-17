package factory;

import exception.BrowserNotSupportedException;
import factory.settings.ChromeDriverSettings;
import factory.settings.EdgeDriverSettings;
import factory.settings.FirefoxDriverSettings;
import factory.settings.ISettings;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class WebDriverFactory {

    public RemoteWebDriver create(String browser, String mode) {
        RemoteWebDriver driver;

        switch(browser) {
            case "chrome": {
                ISettings set = new ChromeDriverSettings();
                driver = new ChromeDriver((ChromeOptions) set.settings(null, mode));
                break;
            }
            case "firefox": {
                ISettings set = new FirefoxDriverSettings();
                driver = new FirefoxDriver((FirefoxOptions) set.settings(null, mode));
                break;
            }
            case "edge": {
                ISettings set = new EdgeDriverSettings();
                driver = new EdgeDriver((EdgeOptions) set.settings(null, mode));
                break;
            }
            case null, default: {
                throw new BrowserNotSupportedException(browser);
            }
        }
        return driver;
    }
}
