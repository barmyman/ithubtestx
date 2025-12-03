import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPage;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class OpenCartTest {

    MainPage mainPage = new MainPage();

    @BeforeAll
    static void setup() {
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = "1920x1080";
        // Увеличим тайм-аут до 8 секунд, если сайт тупит
        Configuration.timeout = 8000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @Test
    @DisplayName("1. Проверка загрузки главной страницы")
    void testMainPageLoad() {
        mainPage.open();
        $("#logo").shouldBe(visible);
    }

    @Test
    @DisplayName("2. Поиск товара")
    void testSearchProduct() {
        mainPage.open().searchFor("MacBook");
        $$(".product-thumb").shouldHave(sizeGreaterThan(0));
    }

    @Test
    @DisplayName("3. Поиск несуществующего товара")
    void testSearchNoProduct() {
        mainPage.open().searchFor("NonExistentProduct123");
        // Проверяем текст в блоке контента
        $("#content").shouldHave(text("There is no product that matches the search criteria."));
    }

    @Test
    @DisplayName("4. Работа с Dropdown: Смена валюты")
    void testChangeCurrency() {
        mainPage.open();
        // В HTML написано "€ Euro", ищем по частичному совпадению "Euro"
        mainPage.changeCurrency("Euro");
        $("strong").shouldHave(text("€"));

        mainPage.changeCurrency("Dollar");
        $("strong").shouldHave(text("$"));
    }

    @Test
    @DisplayName("5. Добавление товара в корзину")
    void testAddToCart() {
        mainPage.open().searchFor("iPhone");
        // Ищем конкретную кнопку добавления в корзину внутри карточки товара
        // Первая кнопка в button-group - это корзина
        $(".product-thumb .button-group button").click();

        // Ждем появления зеленого алерта
        $(".alert-success").shouldBe(visible)
                .shouldHave(text("Success: You have added"));
    }

    @Test
    @DisplayName("6. Валидация пустой формы регистрации")
    void testRegisterValidation() {
        mainPage.open().openRegisterPage();
        // Кнопка Continue
        $("button[type='submit'].btn-primary").click();

        // Проверяем, что появился красный алерт сверху
        $("#alert").shouldBe(visible);
    }

    @Test
    @DisplayName("7. Навигация через меню (Tablets)")
    void testMenuNavigation() {
        mainPage.open();
        // Вместо сложного дропдауна кликаем на простую ссылку "Tablets"
        $(byText("Tablets")).click();

        // Проверяем, что перешли на нужную страницу
        $("#content h2").shouldHave(text("Tablets"));
    }

    @Test
    @DisplayName("8. Проверка футера")
    void testFooterLinks() {
        mainPage.open();
        // Используем JS-клик: это "пробивает" любые перекрытия и гарантированно нажимает ссылку
        com.codeborne.selenide.Selenide.executeJavaScript("arguments[0].click()", $("footer").$(byText("Contact Us")));

        $("#content h1").shouldHave(text("Contact Us"));
    }

    @Test
    @DisplayName("9. Проверка входа с неверным паролем")
    void testInvalidLogin() {
        mainPage.open().openLoginPage();

        $("#input-email").setValue("wrong@email.com");
        $("#input-password").setValue("wrongpass");

        // ! ВАЖНОЕ ИСПРАВЛЕНИЕ:
        // Ищем кнопку именно внутри формы логина, чтобы не нажать на скрытую кнопку в хедере
        $("#form-login button[type='submit']").click();

        // Проверяем алерт об ошибке
        $(".alert-danger").shouldBe(visible);
    }

    @Test
    @DisplayName("10. Проверка заголовка страницы")
    void testPageTitle() {
        mainPage.open();
        $("title").shouldHave(attribute("text", "Your Store"));
    }
}