package tests;

import core.base.BaseTest;
import core.pages.AnonymRecoveryByPhonePage;
import core.pages.AnonymRecoveryPage;
import core.pages.LoginPage;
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
