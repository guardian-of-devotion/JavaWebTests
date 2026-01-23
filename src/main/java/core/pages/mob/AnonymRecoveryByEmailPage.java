package core.pages.mob;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class AnonymRecoveryByEmailPage extends BasePage {
    private SelenideElement mainTitle = $x("//h2[@class='title_text_main' and text()='Почта']");
    private SelenideElement emailFieldTitle = $("[class='field-label']");
    private SelenideElement emailField = $("[name='email']");
    private SelenideElement getCodeButton = $("[name='getCode']");

    {
        verifyPageElements();
    }

    @Step("Проверяем видимость всех элементов на странице восстановления по почте")
    public void verifyPageElements() {
        mainTitle.shouldBe(visible);
        emailFieldTitle.shouldBe(visible);
        emailField.shouldBe(visible);
        getCodeButton.shouldBe(visible);
    }

    @Step("Получаем содержание заголовка")
    public String getMainTitleText() {
        return mainTitle.shouldBe(visible).getText();
    }

    @Step("Получаем содержание подзаголовка")
    public String getEmailFieldTitle() {
        return emailFieldTitle.shouldBe(visible).getText();
    }

    @Step("Заполняем поле почты")
    public void fillEmailField(String email) {
        emailField.shouldBe(visible).setValue(email);
    }

    @Step("Жмем на кнопку получения кода")
    public void getCode() {
        getCodeButton.shouldBe(visible).click();
    }
}
