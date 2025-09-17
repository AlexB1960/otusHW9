package common;

import factory.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class AbsBaseTestSuite {
    protected WebDriver driver;
    protected String mode;
    protected String browser = System.getProperty("browserName").toLowerCase().trim();

    @BeforeEach
    public void initDriver() {
        this.driver = new WebDriverFactory().create(browser, mode);
    }

    @AfterEach
    public void closeDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
