package pages;

import dao.DBTable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.assertj.core.api.Assertions.assertThat;

public class RegisterPage extends AbsBasePage {
    private final By USER_NAME = By.xpath("//*[@type='text']");
    private final By USER_EMAIL = By.xpath("//*[@type='email']");
    private final By USER_PASS = By.xpath("//*[@type='password']");
    private final By BUTTON_SUBMIT = By.cssSelector("button.btn-primary");
    private final By REGISTER_ERROR_BOX = By.cssSelector(".fade");
    //private final By WISHLIST_LABEL = By.cssSelector(".d-flex>h2");
    private final By REGISTER_LABEL = By.cssSelector("#root>div>h2");

    private final Logger log = LogManager.getLogger(RegisterPage.class);

    public RegisterPage(WebDriver driver) {
        super(driver, "/register");
    }

    public void fillRegisterForm(String userName, String userEmail, String userPass) {
        if (userName != null) getElement(USER_NAME).sendKeys(userName);
        if (userPass != null) getElement(USER_PASS).sendKeys(userPass);
        if (userEmail != null) getElement(USER_EMAIL).sendKeys(userEmail);
    }

    public void submitRegisterForm() {
        getElement(BUTTON_SUBMIT).click();
    }

    public void assertRegisterUser(String userName, String userEmail, String userPass) {
        if (waitForCondition(ExpectedConditions.textToBe(REGISTER_LABEL, "Вход в систему"))) {
            String actualText = getElement(REGISTER_LABEL).getText();
            assertThat(actualText).isEqualTo("Вход в систему");
        } else {
            log.info("Невозможно зарегистрироваться с валидными login={}, email={} и password={}", userName, userEmail, userPass);
            assertThat(getElement(REGISTER_LABEL).getText()).isEqualTo("Вход в систему");
        }
    }

    public void assertWrongLoginRegisterUser(String userName) {
        if (waitForCondition(ExpectedConditions.textToBe(REGISTER_LABEL, "Вход в систему"))) {
            log.info("Прошла регистрация с невалидным login={}", userName);
            deleteUserBeforeFall(userName);
            assertThat(getElement(REGISTER_LABEL).getText()).isEqualTo("Регистрация");
        } else {
            String actualText = getElement(REGISTER_ERROR_BOX).getText();
            assertThat(actualText).isEqualTo("Не удалось зарегистрировать пользователя");
        }
    }

    public void assertWrongEmailRegisterUser(String userName, String userEmail) {
        if (waitForCondition(ExpectedConditions.textToBe(REGISTER_LABEL, "Вход в систему"))) { // isVisible(getElement(USER_EMAIL))
            log.info("Прошла регистрация с невалидным E-mail={}", userEmail);
            deleteUserBeforeFall(userName);
            assertThat(getElement(REGISTER_LABEL).getText()).isEqualTo("Регистрация");
        } else {
            String script = "return document.querySelector('#root > div > form > div:nth-child(2) > input').validationMessage;";
            String actualError = null;
            try {
                actualError = (String) ((JavascriptExecutor) driver).executeScript(script);
            } catch (JavascriptException | NullPointerException e) {
                System.out.println(e.getMessage());
            }
            //System.out.println(userEmail + " => " + actualError);
            assertThat(actualError).isNotEqualTo(null);
        }
    }

    public void assertWrongPassRegisterUser(String userName, String userPass) {
        if (waitForCondition(ExpectedConditions.textToBe(REGISTER_LABEL, "Вход в систему"))) {
            log.info("Прошла регистрация с невалидным password={}", userPass);
            deleteUserBeforeFall(userName);
            assertThat(getElement(REGISTER_LABEL).getText()).isEqualTo("Регистрация");
        } else {
            String actualText = getElement(REGISTER_ERROR_BOX).getText();
            assertThat(actualText).isEqualTo("Не удалось зарегистрировать пользователя");
        }
    }

    public void deleteUserBeforeFall(String name) {
        DBTable userTable = new DBTable();
        userTable.deleteUserByNameDB(name);
    }


}
