package core.pages.mob;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class AnonymRecoveryPage extends BasePage {
    private SelenideElement recoveryByPhoneButton = $x("//div[contains(@class,'content-card') and .//div[@class='content-card_data_inner' and text()='Телефон']]");
    private SelenideElement recoveryByEmailButton = $x("//div[contains(@class,'content-card') and .//div[@class='content-card_data_inner' and text()='Электронная почта']]");
    private SelenideElement goToSupportButton = $("a[data-log-click*='support']");

    //a[.//
    {
        verifyPageElements();
    }

    @Step("Проверяем видимость всех элементов на странице восстановления пароля")
    public void verifyPageElements() {
        recoveryByPhoneButton.shouldBe(visible);
        recoveryByEmailButton.shouldBe(visible);
        goToSupportButton.shouldBe(visible);
    }

    @Step("Нажимаем на кнопку восстановления через телефон")
    public void goToRecoveryByPhone() {
        recoveryByPhoneButton.shouldBe(visible).click();
    }

    @Step("Нажимаем на кнопку восстановления через почту")
    public void goToRecoveryByEmail() {
        recoveryByEmailButton.shouldBe(visible).click();
    }

    @Step("Переходим к техподдержке")
    public void goToSupport() {
        goToSupportButton.shouldBe(visible).click();
    }
}
