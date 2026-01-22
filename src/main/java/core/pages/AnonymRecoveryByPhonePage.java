package core.pages;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class AnonymRecoveryByPhonePage extends BasePage {
    private SelenideElement mainTitle = $("[class='ext-registration_h']");
    private SelenideElement phoneFieldTitle = $("[for='field_phone']");
    private SelenideElement phoneField = $("[name='st.r.phone']");
    private SelenideElement countryFieldTitle = $("[for='country']");
    private SelenideElement countryField = $("[id='country']");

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
    }

    @Step("Получаем содержание заголовка")
        public String getMainTitleText() {
            return mainTitle.shouldBe(visible).getText();
        }
    }
