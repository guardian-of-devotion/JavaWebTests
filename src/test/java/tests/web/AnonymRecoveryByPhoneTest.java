package tests.web;

import core.base.BaseTest;
import core.pages.web.AnonymRecoveryByPhonePage;
import core.pages.web.AnonymRecoveryPage;
import core.pages.web.LoginPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnonymRecoveryByPhoneTest extends BaseTest {
    private static LoginPage loginPage;
    private static AnonymRecoveryPage anonymRecoveryPage;
    private static AnonymRecoveryByPhonePage anonymRecoveryByPhonePage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        loginPage = new LoginPage();
    }

    @Epic("Восстановление аккаунта")
    @Feature("Восстановление по номеру телефона")
    @Description("Данный тест проверяет процесс восстановления аккаунта по номеру телефона")
    @Severity(SeverityLevel.CRITICAL)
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

        String countryCode = anonymRecoveryByPhonePage.selectCountryByName("Россия");
        assertEquals("+7", countryCode, "Код страны не совпадает с ожидаемым");
    }
}
