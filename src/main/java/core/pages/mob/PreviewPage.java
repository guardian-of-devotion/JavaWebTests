package core.pages.mob;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class PreviewPage extends BasePage {
    private SelenideElement loginButton = $("[name='loginButton']");
    private SelenideElement registerButton = $("[name='registerButton']");

    {
        verifyPageElements();
    }

    public void verifyPageElements() {
        loginButton.shouldBe(visible);
        registerButton.shouldBe(visible);
    }

    public void goToLogin() {
        loginButton.shouldBe(visible).click();
    }

    public void goToRegister() {
        registerButton.shouldBe(visible).click();
    }

}
