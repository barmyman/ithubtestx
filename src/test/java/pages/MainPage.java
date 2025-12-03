package pages;

import com.codeborne.selenide.Selenide;

public class MainPage extends BasePage {
    public MainPage open() {
        Selenide.open("http://127.0.0.1:8080/");
        return this;
    }
}