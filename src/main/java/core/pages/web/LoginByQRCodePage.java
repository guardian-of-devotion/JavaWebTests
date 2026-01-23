package core.pages.web;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginByQRCodePage extends BasePage {
    private SelenideElement qrCodeWindowTitle = $("[data-l='t,qr_tab']");
    private SelenideElement qrCodeImage = $(".qr_code_image");

    {
        verifyPageElements();
    }

    @Step("Проверяем видимость всех элементов на вкладке входа по QR-коду")
    public void verifyPageElements() {
        qrCodeWindowTitle.shouldBe(visible);
        qrCodeImage.shouldBe(visible);
    }

    @Step("Получаем название вкладки")
    public String getQRCodeWindowTitle() {
        return qrCodeWindowTitle.shouldBe(visible).getText();
    }

    @Step("Проверяем, что картинка QR-кода имеется")
    public boolean isQRCodeExists() {
        return qrCodeImage.shouldBe(visible).exists();
    }
}
