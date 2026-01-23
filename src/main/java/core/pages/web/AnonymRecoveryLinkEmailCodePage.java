package core.pages.web;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class AnonymRecoveryLinkEmailCodePage extends BasePage {
    private SelenideElement mainTitle = $(".ext-registration_h");
    private SelenideElement secondTitle = $(".ext-registration_tx");

    {
        verifyPageElements();
    }

    public void verifyPageElements() {
        mainTitle.shouldBe(visible);
        secondTitle.shouldBe(visible);
    }

    public String getMainTitleText() {
        return mainTitle.shouldBe(visible).getText();
    }

    public String getSecondTitleText() {
        return secondTitle.shouldBe(visible).getText();
    }
}
