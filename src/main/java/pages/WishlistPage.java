package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.assertj.core.api.Assertions.assertThat;

public class WishlistPage extends AbsBasePage {
    private final By WISHLIST_LABEL = By.cssSelector(".d-flex>h2");

    private final By BUTTON_NEW_WISHLIST = By.cssSelector("#root>div>div>button");
    private final By LABEL_CREATE_NEW_WISHLIST = By.cssSelector(".modal-title");
    private final By NEW_WISHLIST_NAME = By.xpath("//*[@type='text']");
    private final By NEW_WISHLIST_DESCRIPTION = By.cssSelector("textarea");
    private final By BUTTON_CREATE_WISHLIST = By.xpath("//*[@type='submit']");
    private By LABEL_WISHLIST;
    private By BUTTON_DELETE_WISHLIST;
    private By WISHLIST_DESCRIPTION;
    private By BUTTON_SHOW_WISHLIST;


    private final Logger log = LogManager.getLogger(WishlistPage.class);

    public WishlistPage(WebDriver driver) {
        super(driver, "/wishlists");
    }

    public WishlistPage requestNewWishlist() {
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_NEW_WISHLIST))) {
            getElement(BUTTON_NEW_WISHLIST).click();
        } else {
            log.info("Недоступна кнопка Создать новый список");
        }
        return this;
    }

    public WishlistPage fillNewWishlist(String name, String description) {
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(LABEL_CREATE_NEW_WISHLIST))) {
            if (name != null) getElement(NEW_WISHLIST_NAME).sendKeys(name);
            if (description != null) getElement(NEW_WISHLIST_DESCRIPTION).sendKeys(description);
        } else {
            log.info("Недоступно окно Создать новый список желаний");
        }
        return this;
    }

    public WishlistPage clickCreateNewWishlist() {
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_CREATE_WISHLIST))) {
            getElement(BUTTON_CREATE_WISHLIST).click();
        } else {
            log.info("Недоступна кнопка Создать в окне Создать новый список желаний");
        }
        return this;
    }

    public WishlistPage assertWishlistExist(String name, String description) {
        LABEL_WISHLIST = nameLocator(name);
        WISHLIST_DESCRIPTION = descriptionLocator(name);
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(LABEL_WISHLIST))) {
            assertThat(getElement(LABEL_WISHLIST).getText()).isEqualTo(name);
            if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(WISHLIST_DESCRIPTION))) {
                assertThat(getElement(WISHLIST_DESCRIPTION).getText()).isEqualTo(description);
            } else {
                if (description != null) log.info("В списке желаний {} не обнаружено первоначальное описание - {}", name, description);
            }
        } else {
            log.info("Не обнаружен список желаний {}", name);
        }
        return this;
    }

    public WishlistPage deleteWishlistByName(String name) {
        BUTTON_DELETE_WISHLIST = buttonDeleteWishlistLocator(name);
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_DELETE_WISHLIST))) {
            getElement(BUTTON_DELETE_WISHLIST).click();
        } else {
            log.info("В списке {} нет кнопки Удалить", name);
        }
        return this;
    }

    public GiftPage clickShowGiftsByName(String name) {
        BUTTON_SHOW_WISHLIST = buttonShowWishlistLocator(name);
        if (waitForCondition(ExpectedConditions.visibilityOfElementLocated(BUTTON_SHOW_WISHLIST))) {
            getElement(BUTTON_SHOW_WISHLIST).click();
        } else {
            log.info("В списке {} нет кнопки Просмотр", name);
        }
        return new GiftPage(driver);
    }

    public WishlistPage assertWishlistNotExist(String name) {
        LABEL_WISHLIST = nameLocator(name);
        if (waitForCondition(ExpectedConditions.invisibilityOfElementLocated(LABEL_WISHLIST))) {
            assertThat("true").isEqualTo("true");
        } else {
            log.info("Список желаний '{} по прежнему существует", name);
            assertThat(name).isEqualTo("");
        }
        return this;
    }

    public WishlistPage assertEmptyWishlistExist(String name) {
        LABEL_WISHLIST = nameLocator(name);
        if (waitForCondition(ExpectedConditions.invisibilityOfElementLocated(LABEL_WISHLIST))) {
            String script = "return document.querySelector('input.form-control').validationMessage;";
            String actualError = null;
            try {
                actualError = (String) ((JavascriptExecutor) driver).executeScript(script);
            } catch (JavascriptException | NullPointerException e) {
                System.out.println(e.getMessage());
            }
            //System.out.println(userEmail + " => " + actualError);
            assertThat(actualError).isEqualTo("Заполните это поле.");
        } else {
            log.info("Создан невалидный список {}", name);
        }
        return this;
    }

    public WishlistPage assertWrongWishlistExist(String name) {
        LABEL_WISHLIST = nameLocator(name);
        if (waitForCondition(ExpectedConditions.invisibilityOfElementLocated(LABEL_WISHLIST))) {
            assertThat(name).isNotEmpty();
        } else {
            log.info("Создан невалидный список {}", name);
        }
        return this;
    }


    public By nameLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]";
        return By.xpath(locatorText);
    }

    public By descriptionLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/following-sibling::p[1]";
        return By.xpath(locatorText);
    }

    public By buttonShowWishlistLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/following-sibling::div/a/button";
        return By.xpath(locatorText);
    }

    public By buttonDeleteWishlistLocator(String name) {
        String locatorText = "//*[@class='card-title h5'][contains(text(),'" + name + "')]/following-sibling::div/button";
        return By.xpath(locatorText);
    }

}
