package core.base;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class BasePage {

    // Пример общих элементов, которые могут использоваться на разных страницах
    protected SelenideElement headerLogo = $("[tsid='toolbar_logo']");
    protected SelenideElement searchField = $("[name='st.query']");
    protected SelenideElement vkServices = $("[data-l='t,vk_ecosystem']");
    protected SelenideElement acceptCookieButton = $("[tsid='cookie-banner_button_2e0c18']");

    @Step("Выполняем поиск по сайту с запросом: {query}")
    public void search(String query) {
        searchField.shouldBe(visible).setValue(query).pressEnter(); }

    @Step("Открываем VK Services")
    public void openVkServices() { vkServices.shouldBe(visible).click(); }

    @Step("Кликаем на логотип OK")
    public void clickLogo() { headerLogo.shouldBe(visible).click(); }

    @Step("Принимаем куки")
    public void acceptCookie() { acceptCookieButton.shouldBe(visible).click(); }

}
