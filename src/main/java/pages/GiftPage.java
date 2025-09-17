package pages;

import dao.DBTable;
import io.github.bonigarcia.wdm.online.GitHubApi;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.assertj.core.api.Assertions.assertThat;

public class GiftPage extends AbsBasePage {
    private final By BUTTON_MY_LISTS = By.cssSelector("a.nav-link:nth-child(1)");
    private final By BUTTON_NEW_WISHLIST = By.cssSelector("#root>div>div>button");
    private final By LABEL_CREATE_NEW_WISHLIST = By.cssSelector(".modal-title");
    private final By NEW_WISHLIST_NAME = By.xpath("//*[@type='text']");
    private final By NEW_WISHLIST_DESCRIPTION = By.cssSelector("textarea");
    private final By BUTTON_CREATE_WISHLIST = By.xpath("//*[@type='submit']");
    private By LABEL_WISHLIST; // = By.xpath("//*/text()[.='TEST_N001']");
    private By BUTTON_DELETE_WISHLIST;
    private By WISHLIST_DESCRIPTION;

    private final By LIST_TITLE = By.xpath("//*[@class='mt-5 container']/h2");
    private final By BUTTON_GIFT_ADD = By.xpath("//*[@class='mb-4 btn btn-primary']");
    private final By BUTTON_DELETE_LIST = By.xpath("//*[@class='mb-4 ms-2 btn btn-danger']");
    private final By TITLE_GIFT_ADD = By.cssSelector(".modal-title.h4");
    private final By INPUT_GIFT_NAME = By.xpath("//*[@class='form-label'][contains(text(),'Название')]/following-sibling::input");
    private final By INPUT_GIFT_DESCRIPTION = By.xpath("//*[@class='form-label'][contains(text(),'Описание')]/following-sibling::textarea");
    private final By INPUT_GIFT_SHOP_LINK = By.xpath("//*[@class='form-label'][contains(text(),'Ссылка на магазин (необязательно)')]/following-sibling::input");
    private final By INPUT_GIFT_PRICE = By.xpath("//*[@class='form-label'][contains(text(),'Цена (необязательно)')]/following-sibling::input");
    private final By INPUT_GIFT_IMAGE_LINK = By.xpath("//*[@class='form-label'][contains(text(),'Ссылка на изображение (необязательно)')]/following-sibling::input");
    private final By BUTTON_GIFT_SUBMIT = By.xpath("//*[@class='btn btn-primary'][contains(text(),'Добавить')]");
    private final By FAILED_ADD_GIFT = By.cssSelector(".mt-5.container");

    private By GIFT_NAME_IN_LIST;
    private By GIFT_DESCRIPTION_IN_LIST;
    private By GIFT_SHOP_LINK_IN_LIST;
    private By GIFT_PRICE_IN_LIST;
    private By GIFT_IMAGE_LINK_IN_LIST;
    private By BUTTON_GIFT_RESERVE;
    private By GIFT_IS_RESERVED;



    private final Logger log = LogManager.getLogger(GiftPage.class);

    public GiftPage(WebDriver driver) {
        super(driver, "/wishlists");
    }

    public GiftPage clickAddGift(String name) {
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_GIFT_ADD))) {
            getElement(BUTTON_GIFT_ADD).click();
        } else {
            log.info("В списке желаний {} нет кнопки Добавить подарок", name);
        }
        return this;
    }

    public GiftPage fillGiftForm(String name, String description, String shopLink, String price, String imageLink) {
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(TITLE_GIFT_ADD))) {
            if (name != null) getElement(INPUT_GIFT_NAME).sendKeys(name);
            if (description != null) getElement(INPUT_GIFT_DESCRIPTION).sendKeys(description);
            if (shopLink != null) getElement(INPUT_GIFT_SHOP_LINK).sendKeys(shopLink);
            if (price != null) getElement(INPUT_GIFT_PRICE).sendKeys(price);
            if (imageLink != null) getElement(INPUT_GIFT_IMAGE_LINK).sendKeys(imageLink);
        } else {
            log.info("Недоступно окно Добавить подарок");
        }
        return this;
    }

    public GiftPage clickSubmitGift() {
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_GIFT_SUBMIT))) {
            getElement(BUTTON_GIFT_SUBMIT).click();
        } else {
            log.info("В окне Добавить подарок нет кнопки Добавить");
        }
        return this;
    }

    public GiftPage assertGiftEmptyInput(String i) {
        String script = "";
        if (i.equals("1")) {
            script = "return document.querySelector('input.form-control').validationMessage;";
        } else if (i.equals("2")) {
            script = "return document.querySelector('textarea.form-control').validationMessage;";
        } else System.exit(-1);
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
        getElement(By.cssSelector(".btn-close")).click();
        return this;
    }

    public GiftPage assertGiftWrongShopLink(String name, String shopLink) {
        //By FAILED_ADD_GIFT = By.cssSelector(".mt-5.container");
        if (waitForCondition(ExpectedConditions.textToBe(FAILED_ADD_GIFT, "Ошибка: Не удалось добавить подарок"))) {
            assertThat(getElement(FAILED_ADD_GIFT).getText()).isEqualTo("Ошибка: Не удалось добавить подарок");
        } else {
            if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".btn-close")))) {
                String script = "return document.querySelector('div.mb-3:nth-child(3) > input:nth-child(2)').validationMessage;";
                String actualText = null;
                try {
                    actualText = (String) ((JavascriptExecutor) driver).executeScript(script);
                } catch (JavascriptException | NullPointerException e) {
                    System.out.println(e.getMessage());
                }
                Assertions.assertEquals("Введите URL.", actualText);
                if (!actualText.equals("Введите URL.")) {
                    log.info("Нет сообщения - Введите URL. " + actualText);
                }
            } else {
                log.info("Была записана неверная ссылка на магазин {} у подарка {}", shopLink, name);
                //assertThat("false").isEqualTo("true");
            }
        }
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".btn-close")))) {
            getElement(By.cssSelector(".btn-close")).click();
        }
        getElement(BUTTON_MY_LISTS).click();
        return this;
    }

    public GiftPage assertGiftWrongPrice(String name, String price) {
        //By FAILED_ADD_GIFT = By.cssSelector(".mt-5.container");
        if (waitForCondition(ExpectedConditions.textToBe(FAILED_ADD_GIFT, "Ошибка: Не удалось добавить подарок"))) {
            assertThat(getElement(FAILED_ADD_GIFT).getText()).isEqualTo("Ошибка: Не удалось добавить подарок");
        }
        getElement(BUTTON_MY_LISTS).click();
        return this;
    }

    public GiftPage assertGiftExist(String name, String description, String shopLink, String price, String imageLink, String MY_WISHLIST) {
        GIFT_NAME_IN_LIST = giftNameLocator(name);
        GIFT_DESCRIPTION_IN_LIST = giftDescriptionLocator(name);
        GIFT_SHOP_LINK_IN_LIST = giftShopLinkLocator(name);
        GIFT_PRICE_IN_LIST = giftPriceLocator(name);
        GIFT_IMAGE_LINK_IN_LIST = giftImageLinkLocator(name);
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(GIFT_NAME_IN_LIST))) {
            assertThat(getElement(GIFT_NAME_IN_LIST).getText()).isEqualTo(name);
            if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(GIFT_DESCRIPTION_IN_LIST))) {
                assertThat(getElement(GIFT_DESCRIPTION_IN_LIST).getText()).isEqualTo(description);
            } else if (description != null) {
                log.info("Подарок {} не содержит введенное описание - {}", name, description);
            }
            if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(GIFT_SHOP_LINK_IN_LIST))) {
                assertThat(getElement(GIFT_SHOP_LINK_IN_LIST).getAttribute("href")).isEqualTo(shopLink);
            } else if (description != null) {
                log.info("Подарок {} не содержит введенную ссылку на магазин - {}", name, shopLink);
            }
            if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(GIFT_PRICE_IN_LIST))) {
                assertThat(getElement(GIFT_PRICE_IN_LIST).getText()).isEqualTo("Цена: " + price + " руб.");
            } else if (description != null) {
                log.info("Подарок {} не содержит введенную цену - {}", name, price);
            }
            if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(GIFT_IMAGE_LINK_IN_LIST))) {
                assertThat(getElement(GIFT_IMAGE_LINK_IN_LIST).getAttribute("src")).isEqualTo(imageLink);
            } else if (description != null) {
                log.info("Подарок {} не содержит введенную ссылку на изображение - {}", name, imageLink);
            }
        } else {
            log.info("Не создан подарок {} с введенными значениями : {}  {}  {}  {}", name, description, shopLink, price, imageLink);
            DBTable dbTable = new DBTable();
            dbTable.deleteWishlistByNameDB(MY_WISHLIST);
            assertThat("false").isEqualTo("GIFT_NAME_IN_LIST");
        }
        return this;
    }

    public GiftPage reserveGift(String name) {
        BUTTON_GIFT_RESERVE = buttonGiftReserveLocator(name);
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_GIFT_RESERVE))) {
            JavascriptExecutor js = ((JavascriptExecutor) driver);
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            unhide(driver, getElement(BUTTON_GIFT_RESERVE));
            if (waitForCondition(ExpectedConditions.elementToBeClickable(BUTTON_GIFT_RESERVE))) {
                getElement(BUTTON_GIFT_RESERVE).click();
            } else {
                log.info("Подарок {} содержит некликабельную кнопкку 'Зарезервировать'", name);

            }
        } else {
            log.info("Подарок {} не содержит кнопкку 'Зарезервировать'", name);
        }
        return this;
    }

    public GiftPage assertGiftReserved(String name) {
        GIFT_IS_RESERVED = GiftReserveLocator(name);
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(GIFT_IS_RESERVED))) {
            if (!getElement(GIFT_IS_RESERVED).getText().equals("Подарок зарезервирован")) {
                log.info("Не удалось зарезервировать подарок {}", name);
            }
            assertThat(getElement(GIFT_IS_RESERVED).getText()).isEqualTo("Подарок зарезервирован");
        } else {
            log.info("Нет сообщения 'Подарок зарезервирован' в карточке подарка {}", name);
        }
        return this;
    }

    public GiftPage unReserveGift(String name) {
        BUTTON_GIFT_RESERVE = buttonGiftReserveLocator(name);
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_GIFT_RESERVE))) {
            JavascriptExecutor js = ((JavascriptExecutor) driver);
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            unhide(driver, getElement(BUTTON_GIFT_RESERVE));
            if (waitForCondition(ExpectedConditions.elementToBeClickable(BUTTON_GIFT_RESERVE))) {
                getElement(BUTTON_GIFT_RESERVE).click();
            } else {
                log.info("Подарок {} содержит некликабельную кнопкку 'Снять резерв'", name);

            }
            getElement(BUTTON_GIFT_RESERVE).click();
        } else {
            log.info("Подарок {} не содержит кнопкку 'Снять резерв'", name);
        }
        return this;
    }

    public GiftPage assertGiftUnreserved(String name) {
        GIFT_IS_RESERVED = GiftReserveLocator(name);
        if (waitForCondition(ExpectedConditions.invisibilityOfElementLocated(GIFT_IS_RESERVED))) {
            assertThat(notAvailable(GIFT_IS_RESERVED)).isTrue();
        } else {
            log.info("Есть сообщение о резерве {} в карточке подарка {}", getElement(GIFT_IS_RESERVED).getText(), name);
        }
        return this;
    }

    public GiftPage deleteGiftList() {
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_DELETE_LIST))) {
            getElement(BUTTON_DELETE_LIST).click();
            if (waitForCondition(ExpectedConditions.elementToBeClickable(BUTTON_MY_LISTS))) {
                unhide(driver, getElement(BUTTON_MY_LISTS));
                getElement(BUTTON_MY_LISTS).click();
            } else {
                log.info("Некликабельная кнопка 'Мои списки'");
            }
        } else {
            log.info("Список {} не содержит кнопкку 'Удалить список'", getElement(LIST_TITLE).getText());
        }
        return this;
    }

    public GiftPage deleteWishlist(String MY_WISHLIST) {
        By DELETE_BUTTON = By.xpath("//*[@class='card-title h5'][contains(text(),'TEST_WISHLIST')]/following-sibling::div/button");
        getElement(DELETE_BUTTON).click();
        return  this;
    }

    public GiftPage assertGiftListDeleted() {
        if (waitForCondition(ExpectedConditions.invisibilityOfElementLocated(LIST_TITLE))) {
            assertThat(waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_NEW_WISHLIST))).isTrue();
        } else {
            log.info("Список {} не был удален", getElement(LIST_TITLE).getText());
        }
        return this;
    }


    public By giftNameLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]";
        return By.xpath(locatorText);
    }

    public By giftDescriptionLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/following-sibling::p[1]";
        return By.xpath(locatorText);
    }

    public By giftShopLinkLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/following-sibling::div/a[@href]";
        return By.xpath(locatorText);
    }

    public By giftPriceLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/following-sibling::p[2]";
        return By.xpath(locatorText);
    }

    public By giftImageLinkLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/preceding-sibling::div/img";
        return By.xpath(locatorText);
    }

    public By buttonGiftReserveLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/following-sibling::div[2]/button";
        return By.xpath(locatorText);
    }

    public By GiftReserveLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/following-sibling::div[2]/small";
        return By.xpath(locatorText);
    }

    // shopLink  //*[@class='card-title h5'][contains(text(),'MyGift')]/following-sibling::div/a
    // imageLink  //*[@class='card-title h5'][contains(text(),'MyGift')]/preceding-sibling::div/img
}
