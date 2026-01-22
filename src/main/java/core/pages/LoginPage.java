package core.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage extends BasePage {
    private SelenideElement searchField = $("[name='st.query']");

    private SelenideElement emailField = $("[name='st.email']");
    private SelenideElement passwordField = $("[name='st.password']");
    private SelenideElement loginButton = $x("//button[.//span[text()='Войти']]");
    private SelenideElement loginByQRButton = $x("//button[@label='Войти по QR-коду']");
    private SelenideElement forgotPasswordButton =$x("//button[text()='Не получается войти?']");
    private SelenideElement registrationButton = $x("//button[.//span[text()='Зарегистрироваться']]");

    // Локаторы для кнопок соцсетей
    private SelenideElement vkButton = $("[data-l='t,vkc']");
    private SelenideElement mailRuButton = $("[data-l='t,mailru']");
    private SelenideElement yandexButton = $("[data-l='t,yandex']");

    // Локаторы для элемента с сообщением об ошибке входа
    private SelenideElement noLoginError = $x("//span[text()='Введите логин']");
    private SelenideElement noPasswordError = $x("//span[text()='Введите пароль']");
    private SelenideElement wrongCredentialsError = $x("//span[text()='Неправильно указан логин и/или пароль']");

    private SelenideElement goToRecoveryButton = $x("//span[.//span[text()='Восстановить']]");


    {
        verifyPageElements();
    }

    @Step("Проверяем видимость всех элементов страницы")
    private void verifyPageElements() {
        searchField.shouldBe(visible);
        emailField.shouldBe(visible);
        passwordField.shouldBe(visible);
        loginButton.shouldBe(visible);
        loginByQRButton.shouldBe(visible);
        forgotPasswordButton.shouldBe(visible);
        registrationButton.shouldBe(visible);
        vkButton.shouldBe(visible);
        mailRuButton.shouldBe(visible);
        yandexButton.shouldBe(visible);
    }

    @Step("Проверяем видимость сообщения об отсутствии логина")
    public boolean isLoginErrorMessageVisible() {
        return noLoginError.shouldBe(visible).exists();
    }

    @Step("Получаем сообщение об ошибке входа из-за отсутствия логина")
    public String getLoginErrorMessageText() {
        return noLoginError.shouldBe(visible).getText();
    }

    @Step("Проверяем видимость сообщения об отсутствии пароля")
    public boolean isPasswordErrorMessageVisible() {
        return noPasswordError.shouldBe(visible).exists();
    }

    @Step("Получаем сообщение об ошибке входа из-за отсутствия пароля")
    public String getPasswordErrorMessageText() {
        return noPasswordError.shouldBe(visible).getText();
    }

    @Step("Проверяем видимость сообщения о неправильном логине и/или пароле")
    public boolean isWrongCredentialsErrorVisible() {
        return wrongCredentialsError.shouldBe(visible).exists();
    }

    @Step("Получаем сообщение об ошибке входа из-за неправильного логина и/или пароля")
    public String getWrongCredentialsErrorMessageText() {
        return wrongCredentialsError.shouldBe(visible).getText();
    }

    @Step("Входим на сайт с логином: {username} и паролем: {password}")
    public void login(String email, String password) {
        emailField.shouldBe(visible).click();
        emailField.shouldBe(visible).sendKeys(email);
        passwordField.shouldBe(visible).click();
        passwordField.shouldBe(visible).sendKeys(password);
        loginButton.shouldBe(visible).click();
    }

    @Step("Вводим пароль: {password}")
    public void setPassword(String password) {
        passwordField.shouldBe(visible).click();
        passwordField.shouldBe(visible).sendKeys(password);
    }

    @Step("Нажимаем на кнопку Войти")
    public void clickLogin() {
        loginButton.shouldBe(visible).click();
    }

    @Step("Пытаемся войти на сайт только с логином")
    public void loginWithEmailOnly(String email) {
        emailField.shouldBe(clickable).click();
        emailField.shouldBe(visible).setValue(email);
        loginButton.shouldBe(clickable).click();
    }

    @Step("Пытаемся войти на сайт только с паролем")
    public void loginWithPasswordOnly(String password) {
        passwordField.shouldBe(visible).click();
        passwordField.shouldBe(visible).sendKeys(password);
        loginButton.shouldBe(visible).click();
    }

    @Step("Переходим на страницу восстановления пароля")
    public void openForgotPasswordPage() {
        forgotPasswordButton.shouldBe(visible).click();
    }

    @Step("Переходим на вход по QR-коду")
    public void goToLoginByQRCode() { loginByQRButton.shouldBe(visible).click(); }

    @Step("Нажимаем на 'Восстановить'")
    public void goToRecovery() {
        goToRecoveryButton.shouldBe(visible).click();
    }

    @Step("Переходим на страницу регистрации")
    public void openRegistrationPage() {
        registrationButton.shouldBe(visible).click();
    }

    @Step("Входим на сайт через VK")
    public void loginWithVK() {
        vkButton.shouldBe(visible).click();
    }

    @Step("Входим на сайт через Mail.ru")
    public void loginWithMailRu() {
        mailRuButton.shouldBe(visible).click();
    }

    @Step("Входим на сайт через Yandex")
    public void loginWithYandex() {
        yandexButton.shouldBe(visible).click();
    }
}
