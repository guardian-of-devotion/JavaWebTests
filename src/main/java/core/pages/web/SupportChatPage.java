package core.pages.web;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class SupportChatPage extends BasePage {
    private SelenideElement supportChatMainTitle = $x("//h2[@title='Служба поддержки']");
    private SelenideElement closeSupportChatButton = $x("//button[@title='Закрыть чат со службой поддержки']");
    private SelenideElement confirmationOfClosingButton = $x("//button[.//span[text()='Да']]");
    private SelenideElement closingConfirmation = $(".confirm-text-main__n9ga2");

    {
        verfiyPageElements();
    }

    @Step("Проверяем видимость всех элементов в окне поддержки")
    public void verfiyPageElements() {
        supportChatMainTitle.shouldBe(visible);
        closeSupportChatButton.shouldBe(visible);
    }

    @Step("Ожидание открытия окна")
    public void waitUntilSupportChatOpened() {
        supportChatMainTitle.shouldBe(visible);

    }

    @Step("Ожидание закрытия окна")
    public void waitUntilSupportChatClosed() {
        supportChatMainTitle.shouldNotBe(visible);
    }

    @Step("Извлекаем заголовок окна")
    public String getSupportChatMainTitle() {
        return supportChatMainTitle.shouldBe(visible).getText();
    }

    @Step("Извлекаем текст подтверждения закрытия окна")
    public String getClosingConfirmationText() {
        return closingConfirmation.shouldBe(visible).getText();
    }

    @Step("Нажимаем на кнопку закрытия окна")
    public void closeSupportChat() {
        closeSupportChatButton.shouldBe(visible).click();
    }

    @Step("Подтверждаем закрытие")
    public void confirmClosing() {
        confirmationOfClosingButton.shouldBe(visible).shouldBe(enabled).click();
    }
}
