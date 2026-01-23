package core.pages.web;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class AnonymRecoveryByEmailPage {
    private SelenideElement mainTitle = $("[class='ext-registration_h']");
    private SelenideElement secondTitle = $("[for='field_email']");
    private SelenideElement emailField = $("[name='email']");
    private SelenideElement getCodeButton = $("[data-l='t,submit']");

    {
        verifyPageElements();
    }

    @Step("Проверяем видимость всех элементов на странице восстановления по почте")
    public void verifyPageElements() {
        mainTitle.shouldBe(visible);
        secondTitle.shouldBe(visible);
        emailField.shouldBe(visible);
        getCodeButton.shouldBe(visible);
    }

    @Step("Получаем содержание заголовка")
    public String getMainTitleText() {
        return mainTitle.shouldBe(visible).getText();
    }

    @Step("Заполняем поле почты")
    public void fillEmailField(String email) {
        emailField.shouldBe(visible).click();
        emailField.shouldBe(visible).sendKeys(email);
    }

    @Step("Нажимаем на кнопку отправки кода")
    public void getCode() {
        getCodeButton.shouldBe(visible).click();
    }

    @Step("Получаем содержание подзаголовка")
    public String getSecondTitleText() {
        return secondTitle.shouldBe(visible).getText();
    }
}
