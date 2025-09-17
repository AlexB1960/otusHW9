package register;

import common.AbsBaseTestSuite;
import dao.DBTable;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.RegisterPage;

public class RegisterPageTest extends AbsBaseTestSuite {
    //private final Logger log = LogManager.getLogger(RegisterPageTest.class);

    public RegisterPageTest() {
        super.mode = "maximize";
    }

    //Positive test
    @ParameterizedTest
    @CsvSource({
            "aaa, q@m.ru, aR_12dhU",
            "aaaaaaaaaaa-.1_B, email123email123email123email123email123email123email123email123@domendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomen.com, Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!",
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa_.1-B, email123email123email123email123email123email123email123email123@domendomendomendomendomendomendomendomendomendomendomendomendom.com, Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!",
            "aaaAburlaka1, Alex@Mail.com, Parol!@#$%^&*()",
            "aaaAburlaka2, Alex@Mail.com, Parol!@#$%^&*()2"
    })
    @Tag("reg001")
    public void registerNewUser(String userName, String userEmail, String userPass) {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.fillRegisterForm(userName, userEmail, userPass);
        registerPage.submitRegisterForm();
        registerPage.assertRegisterUser(userName, userEmail, userPass);
        deleteUser(userName);
    }

    //Negative Login test
    @ParameterizedTest
    @CsvSource({
            "aa, alex1@mail.ru, aR_12dhU",
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaabbbbbb, alex@mail.ru, aR_12dhU",
            "-aaa, alex2@mail.ru, aR_12dhU",
            ".aaa, alex3@mail.ru, aR_12dhU",
            "_aaa, alex4@mail.ru, aR_12dhU",
            "aaa bbb, alex5@mail.ru, aR_12dhU",
            "aaaАлекс, alex6@mail.ru, aR_12dhU",
            "Aburlaka_.1-B, sas1@mail.ru, 123qwe"
    })
    @Tag("reg002")
    public void wrongLoginRegisterNewUser(String userName, String userEmail, String userPass) {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.fillRegisterForm(userName, userEmail, userPass);
        registerPage.submitRegisterForm();
        registerPage.assertWrongLoginRegisterUser(userName);
        if (!userPass.equals("Aburlaka_.1-B")) deleteUser(userName);
    }

    //Negative E-mail test
    @ParameterizedTest
    @CsvSource({
            "aaa01, a@b.r, aR_12dhU",
            "aaa02, email123email123email123email123email123email123email123email123@domendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomendomenN.com, aR_12dhU",
            "aaa03, @mail.ru, aR_12dhU",
            "aaa04, alex@@mail.ru, aR_12dhU",
            "aaa05, alex@-mail.ru, aR_12dhU",
            "aaa06, alex@mail.ru-, aR_12dhU",
            "aaa07, alexmail.ru, aR_12dhU",
            "aaa08, alex@mailru, aR_12dhU",
            "aaa09, alex@, aR_12dhU",
            "aaa10, Алекс@Почта.Рф, aR_12dhU",
            "aaa11, alex@m1 ail.ru, aR_12dhU",
            "aaa12, alex@m!№;%:?*()ail.ru, aR_12dhU"
    })
    @Tag("reg003")
    public void wrongEmailRegisterNewUser(String userName, String userEmail, String userPass) {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.fillRegisterForm(userName, userEmail, userPass);
        registerPage.submitRegisterForm();
        registerPage.assertWrongEmailRegisterUser(userName, userEmail);
        deleteUser(userName);
    }

    //Negative password test
    @ParameterizedTest
    @CsvSource({
            "aaap01, alp01@mail.ru, 1",
            "aaap02, alp02@mail.ru, aR_12dh",
            "aaap03, alp03@mail.ru, Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!Pass123!W",
            "aaap04, alp04@mail.ru, Пароль123",
            "aaap05, alp05@mail.ru, aR_12 dhU"
    })
    @Tag("reg004")
    public void wrongPassRegisterNewUser(String userName, String userEmail, String userPass) {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.fillRegisterForm(userName, userEmail, userPass);
        registerPage.submitRegisterForm();
        registerPage.assertWrongPassRegisterUser(userName, userPass);
        deleteUser(userName);
    }

   /* @AfterAll
    public static void clearUserDB() {
        DBTable userTable = new DBTable();
        userTable.deleteAllUsersLike("aaa%");
    }*/

    public void deleteUser(String name) {
        DBTable userTable = new DBTable();
        userTable.deleteUserByNameDB(name);
    }

/*    public void deleteBarik() {
        ResultSet rs = null;
        DBTable userTable = new DBTable();
        userTable.deleteAllUsersLike("aaa%");
        rs = userTable.findByUserName("aburlaka");
        try {
            System.out.println(rs.getString("username"));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }*/

}
