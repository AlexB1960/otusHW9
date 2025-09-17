package gifts;

import common.AbsBaseTestSuite;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.LoginPage;

public class GiftPageTest extends AbsBaseTestSuite {
    //private final Logger log = LogManager.getLogger(GiftPageTest.class);
    private final String login = System.getProperty("login");
    private final String pass = System.getProperty("password");
    private final String MY_WISHLIST = "TEST_WISHLIST_" + login;

    public GiftPageTest() {
        super.mode="maximize";
    }

    //Positive test
    @ParameterizedTest
    @CsvSource({
            "Gift N01, The first gift, https://shop.ru/, 1200, https://image.com/image.jpg",
            "Подарок, Подарок на русском, https://mail.ru/, 1000, https://mail.ru/image.jpg",
            //"Подарок, картинка на русском сайте, https://mail.ru/, 1000, https://картинка.рф/картинка.jpg",
            "Gift N02, Only necessary inputs,,,",
            "Gift N03, All inputs without shopLink,, 200, https://image.com/image.jpg",
            "Gift N04, All inputs without price, https://shop.ru/,, https://image.com/image.jpg",
            "Gift N05, All inputs without imageLink, https://shop.ru/, 300,",
            "1234567890, 1234567890, https://shop.ru/, 1200, https://image.com/image.jpg",
            "!@#$%^&*(), !@#$%^&*(), https://shop.ru/, 1200, https://image.com/image.jpg",
            "Shop, Спецсимволы в адресе магазина, https://shop!@#$%&*().ru/, 1200, https://image.com/image.jpg",
            "a, b, https://shop.ru/, 1200, https://image.com/image.jpg",
            "Axiomartyo, BrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmyBrokdrohmy, https://shop.ru/, 1200, https://image.com/",
            "AxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyoAxiomartyo12345, Brokdrohmy, https://shop.ru/, 1200, https://image.com/"
    })
    @Tag("gift001")
    public void createGift(String name, String description, String shopLink, String price, String imageLink) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(login, pass);
        loginPage.submitLoginForm()
                .requestNewWishlist()
                .fillNewWishlist(MY_WISHLIST, "Wishlist for testing")
                .clickCreateNewWishlist()
                .assertWishlistExist(MY_WISHLIST, "Wishlist for testing")
                .clickShowGiftsByName(MY_WISHLIST)
                .clickAddGift(MY_WISHLIST)
                .fillGiftForm(name, description, shopLink, price, imageLink)
                .clickSubmitGift()
                .assertGiftExist(name, description, shopLink, price, imageLink, MY_WISHLIST)
                /*.reserveGift(name)
                .assertGiftReserved(name)
                .unReserveGift(name)
                .assertGiftUnreserved(name)*/
                .deleteGiftList()
                .assertGiftListDeleted();
    }

    //Negative test with empty necessary inputs
    @ParameterizedTest
    @CsvSource({
            "a,, https://shop.ru/, 1200, https://image.com/image.jpg, 2",
            ",, https://shop.ru/, 1200, https://image.com/image.jpg, 1",
            ", b, https://shop.ru/, 1200, https://image.com/image.jpg, 1"
    })
    @Tag("gif002")
    public void createWithEmptyInputs(String name, String description, String shopLink, String price, String imageLink, String i) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(login, pass);
        loginPage.submitLoginForm()
                .requestNewWishlist()
                .fillNewWishlist(MY_WISHLIST, "Wishlist for testing")
                .clickCreateNewWishlist()
                .assertWishlistExist(MY_WISHLIST, "Wishlist for testing")
                .clickShowGiftsByName(MY_WISHLIST)
                .clickAddGift(MY_WISHLIST)
                .fillGiftForm(name, description, shopLink, price, imageLink)
                .clickSubmitGift()
                .assertGiftEmptyInput(i)
                .deleteGiftList()
                .assertGiftListDeleted();
    }

    //Negative test for shop link input
    @ParameterizedTest
    @CsvSource({
            "Adress, Адрес магазина без https, htt://shop.ru/, 1200, https://image.com/image.jpg",
            "Adress, Адрес магазина с одним слешем, https:/shop.ru/, 1200, https://image.com/image.jpg",
            "Adress, Адрес магазина без точки, https://shopru/, 1200, https://image.com/image.jpg",
            "Adress, Адрес магазина на русском, https://магазин.рф/, 1200, https://image.com/image.jpg",
            "Adress, Адрес с недопусимыми спецсимволами, https://shop<>^{}|.ru/, 1200, https://image.com/image.jpg"
    })
    @Tag("gif003")
    public void createWrongShopLinkInput(String name, String description, String shopLink, String price, String imageLink) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(login, pass);
        loginPage.submitLoginForm()
                .requestNewWishlist()
                .fillNewWishlist(MY_WISHLIST, "Wishlist for testing")
                .clickCreateNewWishlist()
                .assertWishlistExist(MY_WISHLIST, "Wishlist for testing")
                .clickShowGiftsByName(MY_WISHLIST)
                .clickAddGift(MY_WISHLIST)
                .fillGiftForm(name, description, shopLink, price, imageLink)
                .clickSubmitGift()
                .assertGiftWrongShopLink(name, shopLink)
                .deleteWishlist(MY_WISHLIST)
                .assertGiftListDeleted();
    }

    //Negative test for image link input
    @ParameterizedTest
    @CsvSource({
            "Coffee, Адрес ссылки без https, https://shop.ru/, 1200, htt://image.com/image.jpg",
            "Tea, Адрес ссылки без одного слеша, https://shop.ru/, 1200, https:/image.com/image.jpg",
            "Juice, Адрес ссылки без точки, https://shop.ru/, 1200, https://imagecom/image.jpg"
    })
    @Tag("gif004")
    public void createWrongImageLinkInput(String name, String description, String shopLink, String price, String imageLink) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(login, pass);
        loginPage.submitLoginForm()
                .requestNewWishlist()
                .fillNewWishlist(MY_WISHLIST, "Wishlist for testing")
                .clickCreateNewWishlist()
                .assertWishlistExist(MY_WISHLIST, "Wishlist for testing")
                .clickShowGiftsByName(MY_WISHLIST)
                .clickAddGift(MY_WISHLIST)
                .fillGiftForm(name, description, shopLink, price, imageLink)
                .clickSubmitGift()
                .assertGiftWrongShopLink(name, shopLink)
                .deleteWishlist(MY_WISHLIST)
                .assertGiftListDeleted();
    }

    //Negative test for price input
    @ParameterizedTest
    @CsvSource({
            "Coffee, zero price, https://shop.ru/, 0, https://image.com/image.jpg",
            "Tea, negative price, https://shop.ru/, -1200, https://image.com/image.jpg",
            "Juice, empty price, https://shop.ru/,, https://image.com/image.jpg"
    })
    @Tag("gif005")
    public void createWrongPriceInput(String name, String description, String shopLink, String price, String imageLink) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.fillLoginForm(login, pass);
        loginPage.submitLoginForm()
                .requestNewWishlist()
                .fillNewWishlist(MY_WISHLIST, "Wishlist for testing")
                .clickCreateNewWishlist()
                .assertWishlistExist(MY_WISHLIST, "Wishlist for testing")
                .clickShowGiftsByName(MY_WISHLIST)
                .clickAddGift(MY_WISHLIST)
                .fillGiftForm(name, description, shopLink, price, imageLink)
                .clickSubmitGift()
                .assertGiftWrongPrice(name, price)
                .deleteWishlist(MY_WISHLIST)
                .assertGiftListDeleted();
    }

}
