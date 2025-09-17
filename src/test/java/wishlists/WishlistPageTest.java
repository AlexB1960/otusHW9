package wishlists;

import common.AbsBaseTestSuite;
import dao.DBTable;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.LoginPage;
import pages.WishlistPage;

public class WishlistPageTest extends AbsBaseTestSuite {
    //private final Logger log = LogManager.getLogger(WishlistPageTest.class);
    private final String login = System.getProperty("login");
    private final String pass = System.getProperty("password");

    public WishlistPageTest() {
        super.mode="maximize";
    }

    //Positive test
    @ParameterizedTest
    @CsvSource({
            "Coffee, One coffee",
            "Список, Orange juice",
            "Text, Русский текст",
            "1234, 12345678",
            "!@#$%^&*(), l!@#$%^&*()",
            "List 1,"
    })
    @Tag("wish001")
    public void createWishlist(String name, String description) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(login, pass);
        WishlistPage wishlistPage = loginPage.submitLoginForm();
        wishlistPage
                .requestNewWishlist()
                .fillNewWishlist(name, description)
                .clickCreateNewWishlist()
                .assertWishlistExist(name, description)
                .deleteWishlistByName(name)
                .assertWishlistNotExist(name);
    }

    //Negative test
    @ParameterizedTest
    @CsvSource({
            "a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789, 400 знаков",
            "400 знаков, a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789a123456789"
    })
    @Tag("wish002")
    public void createNegativeWishlist(String name, String description) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(login, pass);
        WishlistPage wishlistPage = loginPage.submitLoginForm();
        wishlistPage
                .requestNewWishlist()
                .fillNewWishlist(name, description)
                .clickCreateNewWishlist()
                .assertWrongWishlistExist(name);
    }

    //Negative empty name test
    @ParameterizedTest
    @CsvSource({
            ", Description",
            ","
    })
    @Tag("wish003")
    public void createEmptyWishlist(String name, String description) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(login, pass);
        WishlistPage wishlistPage = loginPage.submitLoginForm();
        wishlistPage
                .requestNewWishlist()
                .fillNewWishlist(name, description)
                .clickCreateNewWishlist()
                .assertEmptyWishlistExist(name);
    }

    public static void clearWishlistDB(String name) {
        DBTable userTable = new DBTable();
        userTable.deleteWishlistByNameDB(name);
    }

}
