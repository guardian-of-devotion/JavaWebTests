package core.pages.web;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class AnonymRecoveryByPhonePage extends BasePage {
    private SelenideElement mainTitle = $("[class='ext-registration_h']");
    private SelenideElement phoneFieldTitle = $("[for='field_phone']");
    private SelenideElement phoneField = $("[name='st.r.phone']");
    private SelenideElement countryFieldTitle = $("[for='country']");
    private SelenideElement countryField = $("[id='country']");
    private SelenideElement wrongPhoneMessage = $x("//div[text()='Неправильный номер телефона.']");
    private SelenideElement getCodeButton = $("[data-l='t,submit']");

    {
        verifyPageElements();
    }

    @Step("Проверяем видимость всех элементов на странице восстановления по телефону")
    public void verifyPageElements() {
        mainTitle.shouldBe(visible);
        phoneFieldTitle.shouldBe(visible);
        phoneField.shouldBe(visible);
        countryFieldTitle.shouldBe(visible);
        countryField.shouldBe(visible);
        getCodeButton.shouldBe(visible);
    }

    @Step("Получаем содержание заголовка")
    public String getMainTitleText() {
        return mainTitle.shouldBe(visible).getText();
    }

    @Step("Нажимаем на кнопку 'Получить код'")
    public void getCode() {
        getCodeButton.shouldBe(visible).click();
    }

    @Step("Выбираем код страны по названию: {countryName}")
    public String selectCountryByName(String countryName) {
        countryField.shouldBe(visible).click();
        SelenideElement countryItem = $(String.format(".country-select_i[data-name='%s']", countryName));
        countryItem.scrollTo();
        String countryCode = countryItem.find(".country-select_code").text();
        countryItem.click();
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
