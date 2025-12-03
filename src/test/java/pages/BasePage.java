package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;

public class BasePage {

    // === Элементы ===
    private final SelenideElement searchInput = $("input[name='search']");

    // В хедере есть две кнопки поиска (одна мобильная, одна десктоп), берем ту, что в #search
    private final SelenideElement searchButton = $("#search button");

    // Дропдаун My Account. Ищем span с текстом и берем родителя (ссылку)
    private final SelenideElement myAccountDropdown = $(byText("My Account")).closest("a");
    private final SelenideElement registerLink = $(byText("Register"));
    private final SelenideElement loginLink = $(byText("Login"));

    // Кнопка валюты. В твоем HTML это span "Currency" внутри form-currency
    private final SelenideElement currencyButton = $("#form-currency .dropdown-toggle");

    // === Методы ===
    public void searchFor(String text) {
        searchInput.clear();
        searchInput.setValue(text);
        searchButton.click();
    }

    public void openRegisterPage() {
        myAccountDropdown.click();
        registerLink.click();
    }

    public void openLoginPage() {
        myAccountDropdown.click();
        loginLink.click();
    }

    public void changeCurrency(String currencyName) {
        currencyButton.click();
        // Используем withText, чтобы найти "€ Euro" по части "Euro"
        // Или ищем по href, если имя сложное.
        // В твоем случае "Euro" содержится в "€ Euro", так что withText сработает.
        $("ul.dropdown-menu").$(withText(currencyName)).click();
    }
}