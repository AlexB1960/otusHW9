package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginPage extends AbsBasePage {
    private final By USER_NAME = By.xpath("//*[@type='text']");
    private final By USER_PASS = By.xpath("//*[@type='password']");
    private final By BUTTON_SUBMIT = By.cssSelector("button.btn-primary");
    private final By LOGIN_ERROR_BOX = By.cssSelector(".fade");
    private final By WISHLIST_LABEL = By.cssSelector(".d-flex>h2");

    private final Logger log = LogManager.getLogger(LoginPage.class);

    public LoginPage(WebDriver driver) {
        super(driver, "/login");
    }

    public void fillLoginForm(String userName, String userPass) {
        if (userName != null) getElement(USER_NAME).sendKeys(userName);
        if (userPass != null) getElement(USER_PASS).sendKeys(userPass);
    }

    public WishlistPage submitLoginForm() {
        getElement(BUTTON_SUBMIT).click();
        return new WishlistPage(driver);
    }

    public void assertPositiveLogin(String userName, String userPass) {
        if (isAvailable(WISHLIST_LABEL)) {
            String actualText = getElement(WISHLIST_LABEL).getText();
            assertThat(actualText).isEqualTo("Мои списки желаний");
        } else {
            log.info("Невозможно залогиниться с валидными login={} и password={}", userName, userPass);
            assertThat("false").isEqualTo("Мои списки желаний");
        }
    }

    public void assertNegativeLogin(String userName, String userPass) {
        if (isAvailable(LOGIN_ERROR_BOX)) {
            String actualText = getElement(LOGIN_ERROR_BOX).getText();
            assertThat(actualText).isEqualTo("Неверное имя пользователя или пароль");
        } else {
            log.info("Удалось залогиниться с невалидными login={} и password={}", userName, userPass);
            assertThat("false").isEqualTo("Неверное имя пользователя или пароль");
        }
    }

    public void assertEmptyLogin(String i) {
        String script = "return document.querySelector('#root > div > form > div:nth-child(" + i + ") > input').validationMessage;";
        String actualText = null;
        try {
            actualText = (String) ((JavascriptExecutor) driver).executeScript(script);
        } catch (JavascriptException | NullPointerException e) {
            System.out.println(e.getMessage());
        }
        Assertions.assertEquals("Заполните это поле.", actualText);
        if (!actualText.equals("Заполните это поле.")) {
            log.info("Нет сообщения - Заполните это поле. " + actualText);
        }
    }

}
