package tests;

import core.base.BaseTest;
import core.pages.AnonymRecoveryByEmailPage;
import core.pages.AnonymRecoveryPage;
import core.pages.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnonymRecoveryByEmailTest extends BaseTest {
    private static LoginPage loginPage;
    private static AnonymRecoveryPage anonymRecoveryPage;
    private static AnonymRecoveryByEmailPage anonymRecoveryByEmailPage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        loginPage = new LoginPage();
    }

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
        assertEquals(expectedSecondTitleText, actualSecondTitleText, "Заголовок не совпадает");
    }
}
