package core.pages.mob;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class AnonymRecoveryByPhonePage extends BasePage {
    private SelenideElement mainTitle = $x("//h2[@class='title_text_main' and text()='Восстановление']");
    private SelenideElement phoneFieldTitle = $("[class='field-label']");
    private SelenideElement phoneField = $("[name='rfr.phone']");
    private SelenideElement selectCountry = $("[id='countryFlag']");
    private SelenideElement wrongPhoneMessage = $("[class='field_error-descr']");
    private SelenideElement getCodeButton = $("[name='getCode']");

    {
        verifyPageElements();
    }

    @Step("Проверяем видимость всех элементов на странице восстановления по телефону")
    public void verifyPageElements() {
        mainTitle.shouldBe(visible);
        phoneFieldTitle.shouldBe(visible);
        phoneField.shouldBe(visible);
        selectCountry.shouldBe(visible);
        getCodeButton.shouldBe(visible);
    }

    @Step("Получаем содержание заголовка")
    public String getMainTitleText() {
        return mainTitle.shouldBe(visible).getText();
    }

    @Step("Получаем содержание подзаголовка")
    public String getPhoneFieldTitleText() {
        return phoneFieldTitle.shouldBe(visible).getText();
    }

    @Step("Нажимаем на кнопку 'Получить код'")
    public void getCode() {
        getCodeButton.shouldBe(visible).click();
    }

    @Step("Выбираем код страны по названию: {countryName}")
    public String selectCountryByName(String countryName) {
        selectCountry.shouldBe(visible).click();
        SelenideElement countryLink = $$("a[data-view='countryCodeItem']")
                .findBy(text(countryName))
                .shouldBe(visible);
        String countryCode = countryLink.$(".reg_choose_prefix").text();
        countryLink.click();

        return countryCode;
    }

    @Step("Проверяем наличие ошибки при неправильном номере телефона")
    public boolean isWrongPhoneMessageVisible() {
        return wrongPhoneMessage.shouldBe(visible).exists();
    }

    @Step("Получаем текст ошибки при неправильном номере телефона")
    public String wrongPhoneMessageText() {
        return wrongPhoneMessage.shouldBe(visible).getText();
    }
}
