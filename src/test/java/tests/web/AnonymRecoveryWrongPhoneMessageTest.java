package tests.web;

import core.base.BaseTest;
import core.pages.web.AnonymRecoveryByPhonePage;
import core.pages.web.AnonymRecoveryPage;
import core.pages.web.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnonymRecoveryWrongPhoneMessageTest extends BaseTest {
    private static LoginPage loginPage;
    private static AnonymRecoveryPage anonymRecoveryPage;
    private static AnonymRecoveryByPhonePage anonymRecoveryByPhonePage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        loginPage = new LoginPage();
    }

    @Test
    public void anonymRecoveryByPhoneTest() {
        loginPage.login("incorrectUser", "incorrectPassword");

        for (int i = 0; i < 2; i++) {
            loginPage.setPassword("incorrectPassword");
            loginPage.clickLogin();
        }

        loginPage.goToRecovery();
        anonymRecoveryPage = new AnonymRecoveryPage();
        anonymRecoveryPage.goToRecoveryByPhone();
        anonymRecoveryByPhonePage = new AnonymRecoveryByPhonePage();

        String expectedMainTitleText = "Укажите телефон";
        String actualMainTitleText = anonymRecoveryByPhonePage.getMainTitleText();
        assertEquals(expectedMainTitleText, actualMainTitleText, "Заголовок не совпадает");

        anonymRecoveryByPhonePage.selectCountryByName("Россия");
        anonymRecoveryByPhonePage.getCode();

        String expectedWrongPhoneMessageText = "Неправильный номер телефона.";
        String actualWrongMessageText = anonymRecoveryByPhonePage.wrongPhoneMessageText();
        assertEquals(expectedWrongPhoneMessageText, actualWrongMessageText, "Текст ошибки некорректный");
    }
}
