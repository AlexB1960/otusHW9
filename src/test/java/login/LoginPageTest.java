package login;

import common.AbsBaseTestSuite;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import pages.LoginPage;

public class LoginPageTest extends AbsBaseTestSuite {
    //private final Logger log = LogManager.getLogger(LoginPageTest.class);

    public LoginPageTest() {
        super.mode = "maximize";
    }

    //Positive test
    @ParameterizedTest
    @CsvSource({
            "aburlaka, 123qwe",
            "Aburlaka_.1-B, 123qwe"
    })
    @Tag("log001")
    public void positiveLoginTest(String userName, String userPass) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(userName, userPass);
        loginPage.submitLoginForm();
        loginPage.assertPositiveLogin(userName, userPass);
    }

    //Negative test
    @ParameterizedTest
    @CsvSource({
            "aburlaka, qwe",
            "aburlaka_1, 123qwe",
            "Алекс_1!, table/tbody/tr[2]/td[3]",
            "aburlaka, ПроверкаПароля"
    })
    @Tag("log002")
    public void negativeLoginTest(String userName, String userPass) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(userName, userPass);
        loginPage.submitLoginForm();
        loginPage.assertNegativeLogin(userName, userPass);
    }

    //Empty input test
    @ParameterizedTest
    @CsvSource({
            "aburlaka,,2",
            ", 123qwe,1",
            ",,1"
    })
    @Tag("log003")
    public void emptyLoginTest(String userName, String userPass, String i) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(userName, userPass);
        loginPage.submitLoginForm();
        loginPage.assertEmptyLogin(i);
    }

}
