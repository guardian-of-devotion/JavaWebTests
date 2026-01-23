package tests.web;

import core.base.BaseTest;
import core.pages.web.AnonymRecoveryByEmailPage;
import core.pages.web.AnonymRecoveryLinkEmailCodePage;
import core.pages.web.AnonymRecoveryPage;
import core.pages.web.LoginPage;
import io.qameta.allure.*;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(AllureJunit5.class)
public class AnonymRecoveryByEmailTest extends BaseTest {
    private static LoginPage loginPage;
    private static AnonymRecoveryPage anonymRecoveryPage;
    private static AnonymRecoveryByEmailPage anonymRecoveryByEmailPage;
    private static AnonymRecoveryLinkEmailCodePage anonymRecoveryLinkEmailCodePage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        loginPage = new LoginPage();
    }

    @Epic("Восстановление аккаунта")
    @Feature("Восстановление по почте")
    @Description("Данный тест проверяет процесс восстановления аккаунта по почте")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void anonymRecoveryByEmailTest() {
        loginPage.login("incorrectUser", "incorrectPassword");

        for (int i = 0; i < 2; i++) {
            loginPage.setPassword("incorrectPassword");
            loginPage.clickLogin();
        }

        loginPage.goToRecovery();
        anonymRecoveryPage = new AnonymRecoveryPage();
        anonymRecoveryPage.goToRecoveryByEmail();
        anonymRecoveryByEmailPage = new AnonymRecoveryByEmailPage();

        String expectedMainTitleText = "Почта";
        String actualMainTitleText = anonymRecoveryByEmailPage.getMainTitleText();
        String expectedSecondTitleText = "Адрес почты, указанный в вашем профиле";
        String actualSecondTitleText = anonymRecoveryByEmailPage.getSecondTitleText();

        assertEquals(expectedMainTitleText, actualMainTitleText, "Заголовок не совпадает");
        assertEquals(expectedSecondTitleText, actualSecondTitleText, "Подзаголовок не совпадает");

        anonymRecoveryByEmailPage.fillEmailField("example@mail.ru");
        anonymRecoveryByEmailPage.getCode();

        anonymRecoveryLinkEmailCodePage = new AnonymRecoveryLinkEmailCodePage();

        String secondExpectedMainTitleText = "Почта";
        String secondActualMainTitleText = anonymRecoveryLinkEmailCodePage.getMainTitleText();
        String secondExpectedSecondTitleText = "Введите код (6 цифр), который мы отправили по адресу";
        String secondActualSecondTitleText = anonymRecoveryLinkEmailCodePage.getSecondTitleText();

        assertEquals(secondExpectedMainTitleText, secondActualMainTitleText, "Заголовок не совпадает");
        assertEquals(secondExpectedSecondTitleText, secondActualSecondTitleText, "Подзаголовок не совпадает");
    }
}
